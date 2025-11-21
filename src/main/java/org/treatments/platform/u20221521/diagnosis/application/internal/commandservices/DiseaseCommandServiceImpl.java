package org.treatments.platform.u20221521.diagnosis.application.internal.commandservices;

import org.springframework.stereotype.Service;
import org.treatments.platform.u20221521.diagnosis.domain.exceptions.DuplicateDiseaseException;
import org.treatments.platform.u20221521.diagnosis.domain.exceptions.InvalidMortalityRateException;
import org.treatments.platform.u20221521.diagnosis.domain.model.aggregates.Disease;
import org.treatments.platform.u20221521.diagnosis.domain.model.commands.CreateDiseaseCommand;
import org.treatments.platform.u20221521.diagnosis.domain.services.DiseaseCommandService;
import org.treatments.platform.u20221521.diagnosis.infrastructure.persistence.jpa.repositories.DiseaseRepository;

@Service
public class DiseaseCommandServiceImpl implements DiseaseCommandService {
    private final DiseaseRepository diseaseRepository;

    public DiseaseCommandServiceImpl(DiseaseRepository diseaseRepository){
        this.diseaseRepository = diseaseRepository;
    }

    @Override
    public Long handle(CreateDiseaseCommand command){
        if (diseaseRepository.existsByDiseaseNameAndCausativeAgentIdAndDiagnosisId(
                command.diseaseName(),
                command.causativeAgentId(),
                command.diagnosisId())){
            throw new DuplicateDiseaseException(
                    command.diseaseName(),
                    command.causativeAgentId().causativeAgentId(),
                    command.diagnosisId().diagnosisId()
            );
        }
        if (command.mortalityRatePercent() < 0.0f || command.mortalityRatePercent() > 1.0f) {
            throw new InvalidMortalityRateException(command.mortalityRatePercent());
        }

        try {
            // Create and save the disease
            var disease = new Disease(command);
            diseaseRepository.save(disease);
            return disease.getId();
        } catch (Exception e) {
            throw new IllegalArgumentException("Error creating disease: " + e.getMessage());
        }
    }

}
