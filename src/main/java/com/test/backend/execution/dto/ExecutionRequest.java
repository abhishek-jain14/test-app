package com.test.backend.execution.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ExecutionRequest(
        @NotNull Long applicationId,
        @NotBlank String executionType, // FLOW / SUITE / SCENARIO
        Long flowId,
        Long suiteId,
        Long scenarioId,
        Long triggeredBy
) {}
