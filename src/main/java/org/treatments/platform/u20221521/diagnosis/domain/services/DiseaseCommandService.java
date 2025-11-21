package org.treatments.platform.u20221521.diagnosis.domain.services;

import org.treatments.platform.u20221521.diagnosis.domain.model.commands.CreateDiseaseCommand;

public interface DiseaseCommandService {
    Long handle(CreateDiseaseCommand command);
}
