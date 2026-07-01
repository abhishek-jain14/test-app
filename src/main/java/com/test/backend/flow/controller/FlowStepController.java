package com.test.backend.flow.controller;

import com.test.backend.flow.dto.FlowStepRequest;
import com.test.backend.flow.entity.FlowStep;
import com.test.backend.flow.entity.FlowStepField;
import com.test.backend.flow.entity.FlowStepMapping;
import com.test.backend.flow.service.FlowStepService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flows/{flowId}/steps")
@RequiredArgsConstructor
public class FlowStepController {

    private final FlowStepService flowStepService;

    @GetMapping
    public List<FlowStep> findByFlow(@PathVariable Long flowId) {
        return flowStepService.findByFlow(flowId);
    }

    @GetMapping("/{stepId}/fields")
    public List<FlowStepField> fields(@PathVariable Long flowId, @PathVariable Long stepId) {
        return flowStepService.fieldsOf(stepId);
    }

    @GetMapping("/{stepId}/mappings")
    public List<FlowStepMapping> mappings(@PathVariable Long flowId, @PathVariable Long stepId) {
        return flowStepService.mappingsOf(stepId);
    }

    @PostMapping
    public ResponseEntity<FlowStep> addStep(@PathVariable Long flowId, @Valid @RequestBody FlowStepRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(flowStepService.addStep(flowId, req));
    }

    @DeleteMapping("/{stepId}")
    public ResponseEntity<Void> delete(@PathVariable Long flowId, @PathVariable Long stepId) {
        flowStepService.deleteStep(stepId);
        return ResponseEntity.noContent().build();
    }
}
