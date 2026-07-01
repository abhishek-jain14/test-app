package com.test.backend.application.repository;

import com.test.backend.application.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByOwnerUserId(Long ownerUserId);
}
