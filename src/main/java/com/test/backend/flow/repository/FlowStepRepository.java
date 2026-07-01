package com.test.backend.flow.repository;

import com.test.backend.flow.entity.FlowStep;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlowStepRepository extends JpaRepository<FlowStep, Long> {
    List<FlowStep> findByFlowIdOrderByStepOrder(Long flowId);
}
