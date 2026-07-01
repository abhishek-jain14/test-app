package com.test.backend.execution.repository;

import com.test.backend.execution.entity.Execution;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExecutionRepository extends JpaRepository<Execution, Long> {
    List<Execution> findByApplicationIdOrderByStartedAtDesc(Long applicationId);
}
