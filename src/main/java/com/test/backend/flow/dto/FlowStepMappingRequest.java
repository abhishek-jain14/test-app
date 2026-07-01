package com.test.backend.flow.dto;

public record FlowStepMappingRequest(
        String targetField,
        String sourceType,      // LINKED / STATIC
        Long sourceFlowStepId,  // when LINKED
        String sourceField,     // when LINKED
        String staticValue      // when STATIC
) {}
