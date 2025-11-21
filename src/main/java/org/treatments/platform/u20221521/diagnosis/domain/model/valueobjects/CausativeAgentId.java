package org.treatments.platform.u20221521.diagnosis.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

@Embeddable
public record CausativeAgentId(Long causativeAgentId){

    public CausativeAgentId{
        if (causativeAgentId == null || causativeAgentId <=0){
            throw new IllegalArgumentException("Causative Agent Id must be a positive non-null value");
        }
    }

}
