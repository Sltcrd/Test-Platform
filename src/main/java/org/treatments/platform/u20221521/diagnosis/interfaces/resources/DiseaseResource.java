package org.treatments.platform.u20221521.diagnosis.interfaces.resources;

public record DiseaseResource(
        Long id,
        String diseaseName,
        String category,
        Long causativeAgentId,
        Long commonSymptomsId,
        Long transmissionMethodId,
        String preventionMethods,
        Long diagnosisId,
        Float mortalityRatePercent,
        Integer incidenceRatePer100k
) {
}
