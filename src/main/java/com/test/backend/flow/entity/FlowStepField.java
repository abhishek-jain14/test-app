package com.test.backend.flow.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "FLOW_STEP_FIELDS")
@Getter
@Setter
public class FlowStepField {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FLOW_STEP_FIELD_ID")
    private Long flowStepFieldId;

    @Column(name = "FLOW_STEP_ID", nullable = false)
    private Long flowStepId;

    @Column(name = "FIELD_NAME", nullable = false, length = 150)
    private String fieldName;

    @Column(name = "FIELD_TYPE", length = 30)
    private String fieldType;

    @Column(name = "DIRECTION", nullable = false, length = 10)
    private String direction; // INPUT / OUTPUT

    @Column(name = "DEFAULT_VALUE", length = 500)
    private String defaultValue;
}
