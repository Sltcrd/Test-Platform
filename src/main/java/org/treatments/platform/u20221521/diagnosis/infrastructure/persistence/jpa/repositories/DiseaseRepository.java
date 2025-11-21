package org.treatments.platform.u20221521.diagnosis.infrastructure.persistence.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.treatments.platform.u20221521.diagnosis.domain.model.aggregates.Disease;
import org.treatments.platform.u20221521.diagnosis.domain.model.valueobjects.CausativeAgentId;
import org.treatments.platform.u20221521.diagnosis.domain.model.valueobjects.DiagnosisId;

import java.util.List;
@Repository
public interface DiseaseRepository extends JpaRepository<Disease, Long> {

    /**
     * Check if a disease exists with the given name, causative agent ID, and diagnosis ID
     * Used to enforce uniqueness business rule
     *
     * @param diseaseName      the disease name
     * @param causativeAgentId the causative agent identifier
     * @param diagnosisId      the diagnosis identifier
     * @return true if disease exists, false otherwise
     */
    boolean existsByDiseaseNameAndCausativeAgentIdAndDiagnosisId(
            String diseaseName,
            CausativeAgentId causativeAgentId,
            DiagnosisId diagnosisId
    );

    /**
     * Find all diseases by diagnosis ID
     *
     * @param diagnosisId the diagnosis identifier
     * @return List of diseases associated with the diagnosis
     */
    List<Disease> findAllByDiagnosisId(DiagnosisId diagnosisId);
}
