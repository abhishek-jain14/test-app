package com.test.backend.scenario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record ScenarioRequest(
        @NotNull Long featureFileId,
        Long endpointId,
        Long datasetId,
        @NotBlank String name,
        String scenarioType,    // POSITIVE / NEGATIVE
        String source,          // AI / MANUAL / JIRA
        String description,
        String expectedStatusCode,
        String jiraTicketKey,
        Long createdBy,
        List<ScenarioFieldRequest> fields,
        List<ScenarioValidationRequest> validations
) {}
