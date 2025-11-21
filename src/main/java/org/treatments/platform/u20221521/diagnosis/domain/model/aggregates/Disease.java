package org.treatments.platform.u20221521.diagnosis.domain.model.aggregates;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import org.treatments.platform.u20221521.diagnosis.domain.model.commands.CreateDiseaseCommand;
import org.treatments.platform.u20221521.diagnosis.domain.model.valueobjects.*;
import org.treatments.platform.u20221521.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;

@Entity
@Getter
public class Disease  extends AuditableAbstractAggregateRoot<Disease> {
    @NotBlank
    @Column(nullable = false, length = 80)
    private String diseaseName;

    @NotNull
    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private Category category;

    @NotNull
    @Embedded
    @AttributeOverride(name = "causativeAgentId", column = @Column(name = "causative_agent_id", nullable = false))
    private CausativeAgentId causativeAgentId;

    @NotNull
    @Embedded
    @AttributeOverride(name = "commonSymptomsId", column = @Column(name = "common_symptoms_id", nullable = false))
    private CommonSymptomsId commonSymptomsId;

    @NotNull
    @Embedded
    @AttributeOverride(name = "transmissionMethodId", column = @Column(name = "transmission_method_id", nullable = false))
    private TransmissionMethodId transmissionMethodId;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String preventionMethods;

    @NotNull
    @Embedded
    @AttributeOverride(name = "diagnosisId", column = @Column(name = "diagnosis_id", nullable = false))
    private DiagnosisId diagnosisId;

    @NotNull
    @Column(nullable = false)
    private Float mortalityRatePercent;

    @NotNull
    @Column(nullable = false)
    private Integer incidenceRatePer100k;

    protected Disease(){
    }


    public Disease(CreateDiseaseCommand command){
        if (command.mortalityRatePercent() < 0.0f) {
            throw new IllegalArgumentException(
                    "Mortality rate percent must be between 0.0 and 1.0");
        }

        this.diseaseName = command.diseaseName();
        this.category = command.category();
        this.causativeAgentId = command.causativeAgentId();
        this.commonSymptomsId = command.commonSymptomsId();
        this.transmissionMethodId = command.transmissionMethodId();
        this.preventionMethods = command.preventionMethods();
        this.diagnosisId = command.diagnosisId();
        this.mortalityRatePercent = command.mortalityRatePercent();
        this.incidenceRatePer100k = command.incidenceRatePer100k();

    }


}
