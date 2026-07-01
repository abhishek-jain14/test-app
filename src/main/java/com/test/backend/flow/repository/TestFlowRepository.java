package com.test.backend.flow.repository;

import com.test.backend.flow.entity.TestFlow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestFlowRepository extends JpaRepository<TestFlow, Long> {
    List<TestFlow> findByApplicationId(Long applicationId);
}
