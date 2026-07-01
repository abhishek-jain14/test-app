package com.test.backend.execution.controller;

import com.test.backend.execution.dto.ExecutionRequest;
import com.test.backend.execution.dto.ExecutionStepResultRequest;
import com.test.backend.execution.entity.Execution;
import com.test.backend.execution.entity.ExecutionStep;
import com.test.backend.execution.service.ExecutionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/executions")
@RequiredArgsConstructor
public class ExecutionController {

    private final ExecutionService executionService;

    @GetMapping
    public List<Execution> findByApplication(@RequestParam Long applicationId) {
        return executionService.findByApplication(applicationId);
    }

    @GetMapping("/{id}")
    public Execution findById(@PathVariable Long id) {
        return executionService.findById(id);
    }

    @GetMapping("/{id}/steps")
    public List<ExecutionStep> steps(@PathVariable Long id) {
        return executionService.stepsOf(id);
    }

    @PostMapping
    public ResponseEntity<Execution> start(@Valid @RequestBody ExecutionRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(executionService.start(req));
    }

    @PostMapping("/{id}/steps")
    public ResponseEntity<ExecutionStep> recordStep(@PathVariable Long id, @RequestBody ExecutionStepResultRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(executionService.recordStep(id, req));
    }

    @PostMapping("/{id}/finish")
    public Execution finish(@PathVariable Long id, @RequestParam String status) {
        return executionService.finish(id, status);
    }
}
