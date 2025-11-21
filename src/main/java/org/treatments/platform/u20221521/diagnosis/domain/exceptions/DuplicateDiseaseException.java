package org.treatments.platform.u20221521.diagnosis.domain.exceptions;

public class DuplicateDiseaseException extends RuntimeException {
    public DuplicateDiseaseException(String diseaseName, Long causativeAgentId, Long diagnosisId) {
        super(String.format(
                "Disease with name '%s', causative agent ID %d, and diagnosis ID %d already exists",
                diseaseName, causativeAgentId, diagnosisId
        ));
    }
}
