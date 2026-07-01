package com.test.backend.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EndpointRequest(
        @NotNull Long applicationId,
        Long specId,
        @NotBlank String httpMethod,
        @NotBlank String path,
        String summary,
        String requestSchema,
        String responseSchema,
        String tags
) {}
