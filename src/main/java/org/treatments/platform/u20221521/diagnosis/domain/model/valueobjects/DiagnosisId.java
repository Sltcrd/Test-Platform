package org.treatments.platform.u20221521.diagnosis.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

@Embeddable
public record DiagnosisId(Long diagnosisId) {
    public DiagnosisId{
        if (diagnosisId == null || diagnosisId <= 0)
            throw new IllegalArgumentException("Diagnosis Id must be a positive non null value");
    }
}
