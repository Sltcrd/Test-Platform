package org.treatments.platform.u20221521.diagnosis.interfaces.transform;


import org.treatments.platform.u20221521.diagnosis.domain.model.commands.CreateDiseaseCommand;
import org.treatments.platform.u20221521.diagnosis.domain.model.valueobjects.*;
import org.treatments.platform.u20221521.diagnosis.interfaces.resources.CreateDiseaseResource;

public class CreateDiseaseCommandFromResourceAssembler {
    public static CreateDiseaseCommand toCommandFromResource(
            CreateDiseaseResource resource,
            Long diagnosisId) {

        return new CreateDiseaseCommand(
                resource.diseaseName(),
                Category.fromName(resource.category()),
                new CausativeAgentId(resource.causativeAgentId()),
                new CommonSymptomsId(resource.commonSymptomsId()),
                new TransmissionMethodId(resource.transmissionMethodId()),
                resource.preventionMethods(),
                new DiagnosisId(diagnosisId),
                resource.mortalityRatePercent(),
                resource.incidenceRatePer100k()
        );
    }
}
