package com.test.backend.scenario.repository;

import com.test.backend.scenario.entity.FeatureFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeatureFileRepository extends JpaRepository<FeatureFile, Long> {
    List<FeatureFile> findByApplicationId(Long applicationId);
}
