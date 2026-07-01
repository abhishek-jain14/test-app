package com.test.backend.scenario.repository;

import com.test.backend.scenario.entity.ScenarioField;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScenarioFieldRepository extends JpaRepository<ScenarioField, Long> {
    List<ScenarioField> findByScenarioIdOrderByDisplayOrder(Long scenarioId);
}
