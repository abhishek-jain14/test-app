package com.test.backend.scenario.service;

import com.test.backend.exception.ResourceNotFoundException;
import com.test.backend.scenario.dto.FeatureFileRequest;
import com.test.backend.scenario.entity.FeatureFile;
import com.test.backend.scenario.repository.FeatureFileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FeatureFileService {

    private final FeatureFileRepository featureFileRepository;

    public List<FeatureFile> findByApplication(Long applicationId) {
        return featureFileRepository.findByApplicationId(applicationId);
    }

    public FeatureFile findById(Long id) {
        return featureFileRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("FeatureFile", id));
    }

    @Transactional
    public FeatureFile create(FeatureFileRequest req) {
        FeatureFile ff = new FeatureFile();
        ff.setApplicationId(req.applicationId());
        ff.setFileName(req.fileName());
        ff.setFeatureTitle(req.featureTitle());
        return featureFileRepository.save(ff);
    }
}
