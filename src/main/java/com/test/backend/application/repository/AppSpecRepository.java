package com.test.backend.application.repository;

import com.test.backend.application.entity.AppSpec;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppSpecRepository extends JpaRepository<AppSpec, Long> {
    List<AppSpec> findByApplicationId(Long applicationId);
}
