package org.treatments.platform.u20221521.diagnosis.interfaces.transform;

import org.treatments.platform.u20221521.diagnosis.domain.model.aggregates.Disease;
import org.treatments.platform.u20221521.diagnosis.interfaces.resources.DiseaseResource;

public class DiseaseResourceFromEntityAssembler {
    public static DiseaseResource toResourceFromEntity(Disease entity) {
        return new DiseaseResource(
                entity.getId(),
                entity.getDiseaseName(),
                entity.getCategory().getName(),
                entity.getCausativeAgentId().causativeAgentId(),
                entity.getCommonSymptomsId().commonSymptomsId(),
                entity.getTransmissionMethodId().transmissionMethodId(),
                entity.getPreventionMethods(),
                entity.getDiagnosisId().diagnosisId(),
                entity.getMortalityRatePercent(),
                entity.getIncidenceRatePer100k()
        );
    }
}
