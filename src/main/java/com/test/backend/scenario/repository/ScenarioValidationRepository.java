package com.test.backend.scenario.repository;

import com.test.backend.scenario.entity.ScenarioValidation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScenarioValidationRepository extends JpaRepository<ScenarioValidation, Long> {
    List<ScenarioValidation> findByScenarioIdOrderByDisplayOrder(Long scenarioId);
}
