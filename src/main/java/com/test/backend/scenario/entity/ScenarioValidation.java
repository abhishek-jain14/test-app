package com.test.backend.scenario.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "SCENARIO_VALIDATIONS")
@Getter
@Setter
public class ScenarioValidation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "VALIDATION_ID")
    private Long validationId;

    @Column(name = "SCENARIO_ID", nullable = false)
    private Long scenarioId;

    @Column(name = "SOURCE_TYPE", nullable = false, length = 20)
    private String sourceType; // RESPONSE / DATABASE

    @Column(name = "FIELD_NAME", length = 150)
    private String fieldName;

    @Column(name = "DB_TABLE_NAME", length = 150)
    private String dbTableName;

    @Column(name = "DB_COLUMN_NAME", length = 150)
    private String dbColumnName;

    @Column(name = "EXPECTED_VALUE", length = 500)
    private String expectedValue;

    @Column(name = "DISPLAY_ORDER")
    private Integer displayOrder;
}
