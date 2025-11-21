package org.treatments.platform.u20221521.diagnosis.interfaces.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.treatments.platform.u20221521.diagnosis.domain.exceptions.DuplicateDiseaseException;
import org.treatments.platform.u20221521.diagnosis.domain.exceptions.InvalidMortalityRateException;
import org.treatments.platform.u20221521.diagnosis.domain.model.queries.GetDiseaseByIdQuery;
import org.treatments.platform.u20221521.diagnosis.domain.services.DiseaseCommandService;
import org.treatments.platform.u20221521.diagnosis.domain.services.DiseaseQueryService;
import org.treatments.platform.u20221521.diagnosis.interfaces.resources.CreateDiseaseResource;
import org.treatments.platform.u20221521.diagnosis.interfaces.transform.CreateDiseaseCommandFromResourceAssembler;
import org.treatments.platform.u20221521.diagnosis.interfaces.transform.DiseaseResourceFromEntityAssembler;
import org.treatments.platform.u20221521.shared.interfaces.rest.resources.MessageResource;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/treatments/{diagnosisId}/diseases", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Diseases", description = "Disease Management Endpoints")
public class DiseasesController {

    private final DiseaseCommandService diseaseCommandService;
    private final DiseaseQueryService diseaseQueryService;

    public DiseasesController(DiseaseCommandService diseaseCommandService,
                              DiseaseQueryService diseaseQueryService) {
        this.diseaseCommandService = diseaseCommandService;
        this.diseaseQueryService = diseaseQueryService;
    }

    /**
     * POST endpoint to create a new disease
     * @param diagnosisId the diagnosis identifier from path
     * @param resource the disease data
     * @return ResponseEntity with created disease or error message
     */
    @PostMapping
    @Operation(summary = "Create a new disease",
            description = "Creates a new disease associated with a specific diagnosis")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Disease created successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request - Invalid input data"),
            @ApiResponse(responseCode = "409", description = "Conflict - Disease already exists")
    })
    public ResponseEntity<?> createDisease(
            @PathVariable Long diagnosisId,
            @RequestBody CreateDiseaseResource resource) {

        try {
            // Validate diagnosisId from path
            if (diagnosisId == null || diagnosisId <= 0) {
                return ResponseEntity.badRequest()
                        .body(new MessageResource("Diagnosis ID must be a positive value"));
            }

            // Transform resource to command
            var createDiseaseCommand =
                    CreateDiseaseCommandFromResourceAssembler.toCommandFromResource(
                            resource, diagnosisId);

            // Execute command
            var diseaseId = diseaseCommandService.handle(createDiseaseCommand);

            // Query the created disease
            var getDiseaseQuery = new GetDiseaseByIdQuery(diseaseId);
            var disease = diseaseQueryService.handle(getDiseaseQuery);

            // Return response
            if (disease.isEmpty()) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(new MessageResource("Disease was created but could not be retrieved"));
            }

            var diseaseResource = DiseaseResourceFromEntityAssembler.toResourceFromEntity(disease.get());
            return new ResponseEntity<>(diseaseResource, HttpStatus.CREATED);

        } catch (DuplicateDiseaseException e) {
            // Business rule violation: duplicate disease
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new MessageResource(e.getMessage()));

        } catch (InvalidMortalityRateException e) {
            // Business rule violation: invalid mortality rate
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new MessageResource(e.getMessage()));

        } catch (IllegalArgumentException e) {
            // Validation errors
            return ResponseEntity.badRequest()
                    .body(new MessageResource(e.getMessage()));

        } catch (Exception e) {
            // Unexpected errors
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new MessageResource("An unexpected error occurred: " + e.getMessage()));
        }
    }
}
