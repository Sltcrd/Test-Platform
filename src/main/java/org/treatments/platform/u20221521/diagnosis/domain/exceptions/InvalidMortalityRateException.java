package org.treatments.platform.u20221521.diagnosis.domain.exceptions;

public class InvalidMortalityRateException extends RuntimeException {
    public InvalidMortalityRateException(Float rate) {
        super(String.format(
                "Mortality rate %.2f is invalid. Must be between 0.0 and 1.0", rate
        ));
    }
}
