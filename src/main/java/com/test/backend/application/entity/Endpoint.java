package com.test.backend.application.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "ENDPOINTS")
@Getter
@Setter
public class Endpoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ENDPOINT_ID")
    private Long endpointId;

    @Column(name = "APPLICATION_ID", nullable = false)
    private Long applicationId;

    @Column(name = "SPEC_ID")
    private Long specId;

    @Column(name = "HTTP_METHOD", nullable = false, length = 10)
    private String httpMethod;

    @Column(name = "PATH", nullable = false, length = 500)
    private String path;

    @Column(name = "SUMMARY", length = 500)
    private String summary;

    @Lob
    @Column(name = "REQUEST_SCHEMA")
    private String requestSchema; // JSON

    @Lob
    @Column(name = "RESPONSE_SCHEMA")
    private String responseSchema; // JSON

    @Column(name = "TAGS", length = 255)
    private String tags;

    @Column(name = "CREATED_AT", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    void onCreate() {
        this.createdAt = Instant.now();
    }
}
