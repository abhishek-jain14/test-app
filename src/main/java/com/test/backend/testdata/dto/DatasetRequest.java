package com.test.backend.testdata.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatasetRequest(
        @NotNull Long applicationId,
        @NotBlank String datasetName,
        String description
) {}
