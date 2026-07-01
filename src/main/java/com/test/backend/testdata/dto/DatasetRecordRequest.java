package com.test.backend.testdata.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatasetRecordRequest(
        @NotNull Long datasetId,
        String recordName,
        String recordStatus,
        @NotBlank String fieldValuesJson
) {}
