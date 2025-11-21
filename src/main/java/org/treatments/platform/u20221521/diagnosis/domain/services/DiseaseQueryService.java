package org.treatments.platform.u20221521.diagnosis.domain.services;

import org.treatments.platform.u20221521.diagnosis.domain.model.aggregates.Disease;
import org.treatments.platform.u20221521.diagnosis.domain.model.queries.GetAllDiseasesByDiagnosisIdQuery;
import org.treatments.platform.u20221521.diagnosis.domain.model.queries.GetDiseaseByIdQuery;

import java.util.List;
import java.util.Optional;

public interface DiseaseQueryService {
    Optional<Disease> handle(GetDiseaseByIdQuery query);

    List<Disease> handle(GetAllDiseasesByDiagnosisIdQuery query);
}
