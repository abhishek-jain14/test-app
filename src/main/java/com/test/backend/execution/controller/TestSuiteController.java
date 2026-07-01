package com.test.backend.execution.controller;

import com.test.backend.execution.dto.TestSuiteRequest;
import com.test.backend.execution.entity.TestSuite;
import com.test.backend.execution.entity.TestSuiteScenario;
import com.test.backend.execution.service.TestSuiteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suites")
@RequiredArgsConstructor
public class TestSuiteController {

    private final TestSuiteService testSuiteService;

    @GetMapping
    public List<TestSuite> findByApplication(@RequestParam Long applicationId) {
        return testSuiteService.findByApplication(applicationId);
    }

    @GetMapping("/{id}")
    public TestSuite findById(@PathVariable Long id) {
        return testSuiteService.findById(id);
    }

    @GetMapping("/{id}/scenarios")
    public List<TestSuiteScenario> scenarios(@PathVariable Long id) {
        return testSuiteService.scenariosOf(id);
    }

    @PostMapping
    public ResponseEntity<TestSuite> create(@Valid @RequestBody TestSuiteRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(testSuiteService.create(req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        testSuiteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
