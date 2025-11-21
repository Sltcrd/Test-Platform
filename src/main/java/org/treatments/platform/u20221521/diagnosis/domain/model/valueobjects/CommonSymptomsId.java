package org.treatments.platform.u20221521.diagnosis.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

@Embeddable
public record CommonSymptomsId(Long commonSymptomsId) {

    public CommonSymptomsId {
        if (commonSymptomsId == null || commonSymptomsId <= 0) {
            throw new IllegalArgumentException("Common Symptoms ID must be a positive non-null value");
        }
    }
}
