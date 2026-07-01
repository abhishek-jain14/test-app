package com.test.backend.execution.repository;

import com.test.backend.execution.entity.TestSuiteScenario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TestSuiteScenarioRepository extends JpaRepository<TestSuiteScenario, TestSuiteScenario.Id> {
    List<TestSuiteScenario> findById_SuiteId(Long suiteId);
}
