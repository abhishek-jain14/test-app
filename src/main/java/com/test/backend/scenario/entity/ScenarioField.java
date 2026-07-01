package com.test.backend.scenario.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "SCENARIO_FIELDS")
@Getter
@Setter
public class ScenarioField {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SCENARIO_FIELD_ID")
    private Long scenarioFieldId;

    @Column(name = "SCENARIO_ID", nullable = false)
    private Long scenarioId;

    @Column(name = "FIELD_NAME", nullable = false, length = 150)
    private String fieldName;

    @Column(name = "FIELD_TYPE", length = 30)
    private String fieldType;

    @Column(name = "IS_MANDATORY", nullable = false)
    private Integer isMandatory = 0;

    @Column(name = "IS_INCLUDED", nullable = false)
    private Integer isIncluded = 1;

    @Column(name = "DEFAULT_VALUE", length = 500)
    private String defaultValue;

    @Column(name = "DISPLAY_ORDER")
    private Integer displayOrder;
}
