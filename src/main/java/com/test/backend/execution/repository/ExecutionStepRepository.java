package com.test.backend.execution.repository;

import com.test.backend.execution.entity.ExecutionStep;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExecutionStepRepository extends JpaRepository<ExecutionStep, Long> {
    List<ExecutionStep> findByExecutionIdOrderByStepOrder(Long executionId);
}
