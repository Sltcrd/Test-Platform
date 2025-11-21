package org.treatments.platform.u20221521.diagnosis.domain.model.queries;

import org.treatments.platform.u20221521.diagnosis.domain.model.valueobjects.DiagnosisId;

public record GetAllDiseasesByDiagnosisIdQuery(DiagnosisId diagnosisId) {
    public GetAllDiseasesByDiagnosisIdQuery{
        if (diagnosisId == null){
            throw new IllegalArgumentException("diagnosisId cannot be null");
        }
    }
}
