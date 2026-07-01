package com.test.backend.execution.service;

import com.test.backend.exception.ResourceNotFoundException;
import com.test.backend.execution.dto.ExecutionRequest;
import com.test.backend.execution.dto.ExecutionStepResultRequest;
import com.test.backend.execution.entity.Execution;
import com.test.backend.execution.entity.ExecutionStep;
import com.test.backend.execution.repository.ExecutionRepository;
import com.test.backend.execution.repository.ExecutionStepRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExecutionService {

    private final ExecutionRepository executionRepository;
    private final ExecutionStepRepository executionStepRepository;

    public List<Execution> findByApplication(Long applicationId) {
        return executionRepository.findByApplicationIdOrderByStartedAtDesc(applicationId);
    }

    public Execution findById(Long id) {
        return executionRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Execution", id));
    }

    public List<ExecutionStep> stepsOf(Long executionId) {
        return executionStepRepository.findByExecutionIdOrderByStepOrder(executionId);
    }

    @Transactional
    public Execution start(ExecutionRequest req) {
        Execution execution = new Execution();
        execution.setApplicationId(req.applicationId());
        execution.setExecutionType(req.executionType());
        execution.setFlowId(req.flowId());
        execution.setSuiteId(req.suiteId());
        execution.setScenarioId(req.scenarioId());
        execution.setTriggeredBy(req.triggeredBy());
        execution.setStatus("RUNNING");
        return executionRepository.save(execution);
    }

    // Appends one step result to a running execution — called by the test
    // runner after each scenario/flow-step finishes.
    @Transactional
    public ExecutionStep recordStep(Long executionId, ExecutionStepResultRequest req) {
        findById(executionId); // 404s if execution missing

        ExecutionStep step = new ExecutionStep();
        step.setExecutionId(executionId);
        step.setScenarioId(req.scenarioId());
        step.setStepOrder(req.stepOrder());
        step.setStepName(req.stepName());
        step.setIsSuccess(req.success() ? 1 : 0);
        step.setDurationMs(req.durationMs());
        step.setRequestPayload(req.requestPayloadJson());
        step.setResponsePayload(req.responsePayloadJson());
        step.setErrorMessage(req.errorMessage());
        return executionStepRepository.save(step);
    }

    @Transactional
    public Execution finish(Long executionId, String finalStatus) {
        Execution execution = findById(executionId);
        execution.setStatus(finalStatus);
        execution.setFinishedAt(Instant.now());
        return executionRepository.save(execution);
    }
}
