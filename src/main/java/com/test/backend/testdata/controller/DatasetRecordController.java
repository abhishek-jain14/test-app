package com.test.backend.testdata.controller;

import com.test.backend.testdata.dto.DatasetRecordRequest;
import com.test.backend.testdata.entity.DatasetRecord;
import com.test.backend.testdata.service.DatasetRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/datasets/{datasetId}/records")
@RequiredArgsConstructor
public class DatasetRecordController {

    private final DatasetRecordService datasetRecordService;

    @GetMapping
    public List<DatasetRecord> findByDataset(@PathVariable Long datasetId) {
        return datasetRecordService.findByDataset(datasetId);
    }

    @PostMapping
    public ResponseEntity<DatasetRecord> create(@PathVariable Long datasetId, @Valid @RequestBody DatasetRecordRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(datasetRecordService.create(req));
    }

    @DeleteMapping("/{recordId}")
    public ResponseEntity<Void> delete(@PathVariable Long datasetId, @PathVariable Long recordId) {
        datasetRecordService.delete(recordId);
        return ResponseEntity.noContent().build();
    }
}
