package com.test.backend.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ApplicationRequest(
        @NotNull Long ownerUserId,
        @NotBlank String appName,
        String description,
        String environment,
        String baseUrl
) {}
