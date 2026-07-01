package com.test.backend.flow.controller;

import com.test.backend.flow.dto.TestFlowRequest;
import com.test.backend.flow.entity.TestFlow;
import com.test.backend.flow.service.TestFlowService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flows")
@RequiredArgsConstructor
public class TestFlowController {

    private final TestFlowService testFlowService;

    @GetMapping
    public List<TestFlow> findByApplication(@RequestParam Long applicationId) {
        return testFlowService.findByApplication(applicationId);
    }

    @GetMapping("/{id}")
    public TestFlow findById(@PathVariable Long id) {
        return testFlowService.findById(id);
    }

    @PostMapping
    public ResponseEntity<TestFlow> create(@Valid @RequestBody TestFlowRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(testFlowService.create(req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        testFlowService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
