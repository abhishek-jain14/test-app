package com.test.backend.flow.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Wires the output of an earlier step into a later step's input field —
// e.g. "product_id" produced by step 1 feeds the "id" input of step 3.
@Entity
@Table(name = "FLOW_STEP_MAPPINGS")
@Getter
@Setter
public class FlowStepMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MAPPING_ID")
    private Long mappingId;

    @Column(name = "FLOW_STEP_ID", nullable = false)
    private Long flowStepId; // the step whose input is being set

    @Column(name = "TARGET_FIELD", nullable = false, length = 150)
    private String targetField;

    @Column(name = "SOURCE_TYPE", nullable = false, length = 20)
    private String sourceType; // LINKED / STATIC

    @Column(name = "SOURCE_FLOW_STEP_ID")
    private Long sourceFlowStepId; // when LINKED: which prior step

    @Column(name = "SOURCE_FIELD", length = 150)
    private String sourceField; // when LINKED: which output field

    @Column(name = "STATIC_VALUE", length = 500)
    private String staticValue; // when STATIC
}
