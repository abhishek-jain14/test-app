package com.test.backend.flow.repository;

import com.test.backend.flow.entity.FlowStepField;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlowStepFieldRepository extends JpaRepository<FlowStepField, Long> {
    List<FlowStepField> findByFlowStepId(Long flowStepId);
}
