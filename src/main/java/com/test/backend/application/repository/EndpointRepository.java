package com.test.backend.application.repository;

import com.test.backend.application.entity.Endpoint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EndpointRepository extends JpaRepository<Endpoint, Long> {
    List<Endpoint> findByApplicationId(Long applicationId);
    List<Endpoint> findBySpecId(Long specId);
}
