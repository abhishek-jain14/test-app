package com.test.backend.scenario.dto;

public record ScenarioFieldRequest(
        String fieldName,
        String fieldType,
        boolean mandatory,
        boolean included,
        String defaultValue,
        Integer displayOrder
) {}
