package com.test.backend.execution.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record TestSuiteRequest(
        @NotNull Long applicationId,
        @NotBlank String suiteName,
        String description,
        List<Long> scenarioIds
) {}
