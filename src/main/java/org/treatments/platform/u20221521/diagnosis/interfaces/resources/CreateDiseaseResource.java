package org.treatments.platform.u20221521.diagnosis.interfaces.resources;

public record CreateDiseaseResource(
        String diseaseName,
        String category,
        Long causativeAgentId,
        Long commonSymptomsId,
        Long transmissionMethodId,
        String preventionMethods,
        Float mortalityRatePercent,
        Integer incidenceRatePer100k
) {
    /**
     * Validation constructor
     */
    public CreateDiseaseResource {
        if (diseaseName == null || diseaseName.isBlank()) {
            throw new IllegalArgumentException("Disease name is required");
        }
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Category is required");
        }
        if (causativeAgentId == null || causativeAgentId <= 0) {
            throw new IllegalArgumentException("Causative agent ID must be positive");
        }
        if (commonSymptomsId == null || commonSymptomsId <= 0) {
            throw new IllegalArgumentException("Common symptoms ID must be positive");
        }
        if (transmissionMethodId == null || transmissionMethodId <= 0) {
            throw new IllegalArgumentException("Transmission method ID must be positive");
        }
        if (preventionMethods == null || preventionMethods.isBlank()) {
            throw new IllegalArgumentException("Prevention methods is required");
        }
        if (mortalityRatePercent == null) {
            throw new IllegalArgumentException("Mortality rate percent is required");
        }
        if (incidenceRatePer100k == null) {
            throw new IllegalArgumentException("Incidence rate per 100k is required");
        }
    }
}