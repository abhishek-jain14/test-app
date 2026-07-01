package com.test.backend.flow.dto;

import jakarta.validation.constraints.NotNull;

import java.util.List;

public record FlowStepRequest(
        @NotNull Long scenarioId,
        @NotNull Integer stepOrder,
        String runCondition,
        List<FlowStepFieldRequest> fields,
        List<FlowStepMappingRequest> mappings
) {}
