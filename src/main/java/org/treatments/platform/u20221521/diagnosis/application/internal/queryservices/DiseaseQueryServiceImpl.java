package org.treatments.platform.u20221521.diagnosis.application.internal.queryservices;

import org.springframework.stereotype.Service;
import org.treatments.platform.u20221521.diagnosis.domain.model.aggregates.Disease;
import org.treatments.platform.u20221521.diagnosis.domain.model.queries.GetAllDiseasesByDiagnosisIdQuery;
import org.treatments.platform.u20221521.diagnosis.domain.model.queries.GetDiseaseByIdQuery;
import org.treatments.platform.u20221521.diagnosis.domain.services.DiseaseQueryService;
import org.treatments.platform.u20221521.diagnosis.infrastructure.persistence.jpa.repositories.DiseaseRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DiseaseQueryServiceImpl implements DiseaseQueryService {

    private final DiseaseRepository diseaseRepository;

    public DiseaseQueryServiceImpl(DiseaseRepository diseaseRepository) {
        this.diseaseRepository = diseaseRepository;
    }

    /**
     * Handles retrieving a disease by its ID
     * @param query the get disease by id query
     * @return Optional containing the disease if found
     */
    @Override
    public Optional<Disease> handle(GetDiseaseByIdQuery query) {
        return diseaseRepository.findById(query.diseaseId());
    }

    /**
     * Handles retrieving all diseases by diagnosis ID
     * @param query the get all diseases by diagnosis id query
     * @return List of diseases associated with the diagnosis
     */
    @Override
    public List<Disease> handle(GetAllDiseasesByDiagnosisIdQuery query) {
        return diseaseRepository.findAllByDiagnosisId(query.diagnosisId());
    }
}