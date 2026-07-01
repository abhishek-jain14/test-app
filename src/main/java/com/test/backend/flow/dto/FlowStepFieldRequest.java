package com.test.backend.flow.dto;

public record FlowStepFieldRequest(
        String fieldName,
        String fieldType,
        String direction,   // INPUT / OUTPUT
        String defaultValue
) {}
