package com.test.backend.testdata.repository;

import com.test.backend.testdata.entity.Dataset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DatasetRepository extends JpaRepository<Dataset, Long> {
    List<Dataset> findByApplicationId(Long applicationId);
}
