package com.test.backend.scenario.controller;

import com.test.backend.scenario.dto.FeatureFileRequest;
import com.test.backend.scenario.entity.FeatureFile;
import com.test.backend.scenario.service.FeatureFileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feature-files")
@RequiredArgsConstructor
public class FeatureFileController {

    private final FeatureFileService featureFileService;

    @GetMapping
    public List<FeatureFile> findByApplication(@RequestParam Long applicationId) {
        return featureFileService.findByApplication(applicationId);
    }

    @GetMapping("/{id}")
    public FeatureFile findById(@PathVariable Long id) {
        return featureFileService.findById(id);
    }

    @PostMapping
    public ResponseEntity<FeatureFile> create(@Valid @RequestBody FeatureFileRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(featureFileService.create(req));
    }
}
