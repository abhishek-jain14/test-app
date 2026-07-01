package com.test.backend.testdata.controller;

import com.test.backend.testdata.dto.DatasetRequest;
import com.test.backend.testdata.entity.Dataset;
import com.test.backend.testdata.service.DatasetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/datasets")
@RequiredArgsConstructor
public class DatasetController {

    private final DatasetService datasetService;

    @GetMapping
    public List<Dataset> findByApplication(@RequestParam Long applicationId) {
        return datasetService.findByApplication(applicationId);
    }

    @GetMapping("/{id}")
    public Dataset findById(@PathVariable Long id) {
        return datasetService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Dataset> create(@Valid @RequestBody DatasetRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(datasetService.create(req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        datasetService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
