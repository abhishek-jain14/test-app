package com.test.backend.scenario.repository;

import com.test.backend.scenario.entity.Scenario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScenarioRepository extends JpaRepository<Scenario, Long> {
    List<Scenario> findByFeatureFileId(Long featureFileId);
    List<Scenario> findByEndpointId(Long endpointId);
}
