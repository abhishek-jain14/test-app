package com.test.backend.flow.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "FLOW_STEPS")
@Getter
@Setter
public class FlowStep {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FLOW_STEP_ID")
    private Long flowStepId;

    @Column(name = "FLOW_ID", nullable = false)
    private Long flowId;

    @Column(name = "SCENARIO_ID", nullable = false)
    private Long scenarioId;

    @Column(name = "STEP_ORDER", nullable = false)
    private Integer stepOrder;

    @Column(name = "RUN_CONDITION", length = 20)
    private String runCondition = "ALWAYS"; // ALWAYS / ON_SUCCESS / ON_FAILURE
}
