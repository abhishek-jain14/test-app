package com.test.backend.application.service;

import com.test.backend.application.dto.ApplicationRequest;
import com.test.backend.application.entity.Application;
import com.test.backend.application.repository.ApplicationRepository;
import com.test.backend.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    public List<Application> findAll() {
        return applicationRepository.findAll();
    }

    public Application findById(Long id) {
        return applicationRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Application", id));
    }

    public List<Application> findByOwner(Long ownerUserId) {
        return applicationRepository.findByOwnerUserId(ownerUserId);
    }

    @Transactional
    public Application create(ApplicationRequest req) {
        Application app = new Application();
        app.setOwnerUserId(req.ownerUserId());
        app.setAppName(req.appName());
        app.setDescription(req.description());
        if (req.environment() != null) app.setEnvironment(req.environment());
        app.setBaseUrl(req.baseUrl());
        return applicationRepository.save(app);
    }

    @Transactional
    public Application update(Long id, ApplicationRequest req) {
        Application app = findById(id);
        app.setAppName(req.appName());
        app.setDescription(req.description());
        if (req.environment() != null) app.setEnvironment(req.environment());
        app.setBaseUrl(req.baseUrl());
        return applicationRepository.save(app);
    }

    @Transactional
    public void delete(Long id) {
        if (!applicationRepository.existsById(id)) {
            throw ResourceNotFoundException.of("Application", id);
        }
        applicationRepository.deleteById(id);
    }
}
