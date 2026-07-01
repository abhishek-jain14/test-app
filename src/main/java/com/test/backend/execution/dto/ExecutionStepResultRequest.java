package com.test.backend.execution.dto;

public record ExecutionStepResultRequest(
        Long scenarioId,
        Integer stepOrder,
        String stepName,
        boolean success,
        Long durationMs,
        String requestPayloadJson,
        String responsePayloadJson,
        String errorMessage
) {}
