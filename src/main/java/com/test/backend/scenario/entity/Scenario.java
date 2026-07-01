package com.test.backend.scenario.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

// Core linking table: every scenario belongs to a feature_file, and
// optionally to an endpoint (application package) and a dataset
// (testdata package). Since everything now lives in one schema, these
// are real foreign keys — see V1__init.sql.
@Entity
@Table(name = "SCENARIOS")
@Getter
@Setter
public class Scenario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SCENARIO_ID")
    private Long scenarioId;

    @Column(name = "FEATURE_FILE_ID", nullable = false)
    private Long featureFileId;

    @Column(name = "ENDPOINT_ID")
    private Long endpointId;

    @Column(name = "DATASET_ID")
    private Long datasetId;

    @Column(name = "NAME", nullable = false, length = 255)
    private String name;

    @Column(name = "SCENARIO_TYPE", nullable = false, length = 20)
    private String scenarioType = "POSITIVE"; // POSITIVE / NEGATIVE

    @Column(name = "SOURCE", nullable = false, length = 20)
    private String source = "MANUAL"; // AI / MANUAL / JIRA

    @Column(name = "STATUS", nullable = false, length = 20)
    private String status = "DRAFT"; // DRAFT / READY / DEPRECATED

    @Column(name = "DESCRIPTION", length = 1000)
    private String description;

    @Column(name = "EXPECTED_STATUS_CODE", length = 10)
    private String expectedStatusCode;

    @Column(name = "JIRA_TICKET_KEY", length = 50)
    private String jiraTicketKey;

    @Lob
    @Column(name = "GHERKIN_TEXT")
    private String gherkinText;

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Column(name = "CREATED_AT", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "UPDATED_AT", nullable = false)
    private Instant updatedAt;

    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = Instant.now();
    }
}
