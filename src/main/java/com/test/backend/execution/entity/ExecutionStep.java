package com.test.backend.execution.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "EXECUTION_STEPS")
@Getter
@Setter
public class ExecutionStep {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EXECUTION_STEP_ID")
    private Long executionStepId;

    @Column(name = "EXECUTION_ID", nullable = false)
    private Long executionId;

    @Column(name = "SCENARIO_ID")
    private Long scenarioId;

    @Column(name = "STEP_ORDER", nullable = false)
    private Integer stepOrder;

    @Column(name = "STEP_NAME", length = 255)
    private String stepName;

    @Column(name = "IS_SUCCESS", nullable = false)
    private Integer isSuccess = 0;

    @Column(name = "DURATION_MS")
    private Long durationMs;

    @Lob
    @Column(name = "REQUEST_PAYLOAD")
    private String requestPayload;

    @Lob
    @Column(name = "RESPONSE_PAYLOAD")
    private String responsePayload;

    @Column(name = "ERROR_MESSAGE", length = 2000)
    private String errorMessage;

    @Column(name = "EXECUTED_AT", nullable = false, updatable = false)
    private Instant executedAt;

    @PrePersist
    void onCreate() {
        this.executedAt = Instant.now();
    }
}
