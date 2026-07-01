package com.test.backend.testdata.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "DATASET_RECORDS")
@Getter
@Setter
public class DatasetRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RECORD_ID")
    private Long recordId;

    @Column(name = "DATASET_ID", nullable = false)
    private Long datasetId;

    @Column(name = "RECORD_NAME", length = 150)
    private String recordName;

    @Column(name = "RECORD_STATUS", length = 20)
    private String recordStatus = "VALID"; // VALID / WARN / INVALID

    @Lob
    @Column(name = "FIELD_VALUES", nullable = false)
    private String fieldValues; // JSON

    @Column(name = "CREATED_AT", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    void onCreate() {
        this.createdAt = Instant.now();
    }
}
