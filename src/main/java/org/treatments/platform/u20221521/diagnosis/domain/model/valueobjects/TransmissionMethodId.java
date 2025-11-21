package org.treatments.platform.u20221521.diagnosis.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

/**
 * Transmission Method Id Value Object
 * Represents an identifier for a transmission method in another bounded context
 * @param transmissionMethodId the identifier value
 * @author [Velit]
 */
@Embeddable
public record TransmissionMethodId(Long transmissionMethodId) {

    /**
     * Constructor with validation
     * @throws IllegalArgumentException if id is null or less than or equal to zero
     */

    public TransmissionMethodId {
        if (transmissionMethodId == null || transmissionMethodId <= 0) {
            throw new IllegalArgumentException("Transmission Method ID must be a positive non-null value");
        }
    }
}
