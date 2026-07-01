package com.test.backend.scenario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FeatureFileRequest(
        @NotNull Long applicationId,
        @NotBlank String fileName,
        String featureTitle
) {}
