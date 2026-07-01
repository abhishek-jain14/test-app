package com.test.backend.scenario.controller;

import com.test.backend.scenario.dto.ScenarioRequest;
import com.test.backend.scenario.entity.Scenario;
import com.test.backend.scenario.entity.ScenarioField;
import com.test.backend.scenario.entity.ScenarioValidation;
import com.test.backend.scenario.service.ScenarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scenarios")
@RequiredArgsConstructor
public class ScenarioController {

    private final ScenarioService scenarioService;

    @GetMapping
    public List<Scenario> findByFeatureFile(@RequestParam Long featureFileId) {
        return scenarioService.findByFeatureFile(featureFileId);
    }

    @GetMapping("/{id}")
    public Scenario findById(@PathVariable Long id) {
        return scenarioService.findById(id);
    }

    @GetMapping("/{id}/fields")
    public List<ScenarioField> fields(@PathVariable Long id) {
        return scenarioService.fieldsOf(id);
    }

    @GetMapping("/{id}/validations")
    public List<ScenarioValidation> validations(@PathVariable Long id) {
        return scenarioService.validationsOf(id);
    }

    @PostMapping
    public ResponseEntity<Scenario> create(@Valid @RequestBody ScenarioRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(scenarioService.create(req));
    }

    @PostMapping("/{id}/generate-gherkin")
    public Scenario generateGherkin(@PathVariable Long id,
                                     @RequestParam String featureName,
                                     @RequestParam(required = false) String linkedDatasetName) {
        return scenarioService.generateGherkin(id, featureName, linkedDatasetName);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        scenarioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
