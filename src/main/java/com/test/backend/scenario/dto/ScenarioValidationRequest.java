package com.test.backend.scenario.dto;

public record ScenarioValidationRequest(
        String sourceType,     // RESPONSE / DATABASE
        String fieldName,      // when RESPONSE
        String dbTableName,    // when DATABASE
        String dbColumnName,   // when DATABASE
        String expectedValue,
        Integer displayOrder
) {}
