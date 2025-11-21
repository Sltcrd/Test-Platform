package org.treatments.platform.u20221521.diagnosis.domain.model.commands;

import org.treatments.platform.u20221521.diagnosis.domain.model.valueobjects.*;

public record CreateDiseaseCommand (
        String diseaseName,
        Category category,
        CausativeAgentId causativeAgentId,
        CommonSymptomsId commonSymptomsId,
        TransmissionMethodId transmissionMethodId,
        String preventionMethods,
        DiagnosisId diagnosisId,
        Float mortalityRatePercent,
        Integer incidenceRatePer100k
){
    public CreateDiseaseCommand{
        if (diseaseName == null || diseaseName.isBlank()){
            throw new IllegalArgumentException("Disease name cannot be null or blank");
        }
        if (diseaseName.length() > 80) {
            throw new IllegalArgumentException("Disease name cannot exceed 80 characters");
        }
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }
        if (causativeAgentId == null) {
            throw new IllegalArgumentException("Causative agent ID cannot be null");
        }
        if (commonSymptomsId == null) {
            throw new IllegalArgumentException("Common symptoms ID cannot be null");
        }
        if (transmissionMethodId == null) {
            throw new IllegalArgumentException("Transmission method ID cannot be null");
        }
        if (preventionMethods == null || preventionMethods.isBlank()) {
            throw new IllegalArgumentException("Prevention methods cannot be null or blank");
        }
        if (preventionMethods.length() > 50) {
            throw new IllegalArgumentException("Prevention methods cannot exceed 50 characters");
        }
        if (diagnosisId == null) {
            throw new IllegalArgumentException("Diagnosis ID cannot be null");
        }
        if (mortalityRatePercent == null) {
            throw new IllegalArgumentException("Mortality rate percent cannot be null");
        }
        if (incidenceRatePer100k == null) {
            throw new IllegalArgumentException("Incidence rate per 100k cannot be null");
        }
    }
}
