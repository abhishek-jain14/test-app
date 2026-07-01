package com.test.backend.execution.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "EXECUTIONS")
@Getter
@Setter
public class Execution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EXECUTION_ID")
    private Long executionId;

    @Column(name = "APPLICATION_ID", nullable = false)
    private Long applicationId;

    @Column(name = "EXECUTION_TYPE", nullable = false, length = 20)
    private String executionType; // FLOW / SUITE / SCENARIO

    @Column(name = "FLOW_ID")
    private Long flowId;

    @Column(name = "SUITE_ID")
    private Long suiteId;

    @Column(name = "SCENARIO_ID")
    private Long scenarioId;

    @Column(name = "TRIGGERED_BY")
    private Long triggeredBy;

    @Column(name = "STATUS", nullable = false, length = 20)
    private String status = "RUNNING"; // RUNNING/PASSED/FAILED/STOPPED

    @Column(name = "STARTED_AT", nullable = false, updatable = false)
    private Instant startedAt;

    @Column(name = "FINISHED_AT")
    private Instant finishedAt;

    @PrePersist
    void onCreate() {
        this.startedAt = Instant.now();
    }
}
