package com.test.backend.execution.repository;

import com.test.backend.execution.entity.TestSuite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestSuiteRepository extends JpaRepository<TestSuite, Long> {
    List<TestSuite> findByApplicationId(Long applicationId);
}
