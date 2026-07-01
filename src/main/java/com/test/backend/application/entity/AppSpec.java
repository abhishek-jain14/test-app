package com.test.backend.application.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "APP_SPECS")
@Getter
@Setter
public class AppSpec {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SPEC_ID")
    private Long specId;

    @Column(name = "APPLICATION_ID", nullable = false)
    private Long applicationId;

    @Column(name = "SPEC_TYPE", nullable = false, length = 20)
    private String specType; // SWAGGER / DOM / GRAPHQL / RAML

    @Column(name = "FILE_NAME", nullable = false, length = 255)
    private String fileName;

    @Column(name = "FILE_PATH", nullable = false, length = 1000)
    private String filePath;

    @Column(name = "PARSE_STATUS", nullable = false, length = 20)
    private String parseStatus = "PENDING"; // PENDING/PARSED/FAILED

    @Column(name = "PARSE_ERROR", length = 2000)
    private String parseError;

    @Column(name = "UPLOADED_AT", nullable = false, updatable = false)
    private Instant uploadedAt;

    @PrePersist
    void onCreate() {
        this.uploadedAt = Instant.now();
    }
}
