package org.treatments.platform.u20221521.diagnosis.domain.model.queries;

public record GetDiseaseByIdQuery(Long diseaseId) {
    public GetDiseaseByIdQuery{
        if (diseaseId == null || diseaseId <= 0){
            throw new IllegalArgumentException("DiseaseId must be a positive non-null value");
        }
    }
}
