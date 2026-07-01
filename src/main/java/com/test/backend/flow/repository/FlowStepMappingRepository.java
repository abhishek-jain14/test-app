package com.test.backend.flow.repository;

import com.test.backend.flow.entity.FlowStepMapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlowStepMappingRepository extends JpaRepository<FlowStepMapping, Long> {
    List<FlowStepMapping> findByFlowStepId(Long flowStepId);
}
