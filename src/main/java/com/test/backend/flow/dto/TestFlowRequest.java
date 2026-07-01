package com.test.backend.flow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TestFlowRequest(
        @NotNull Long applicationId,
        @NotBlank String flowName,
        String description
) {}
