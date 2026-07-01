package com.test.backend.testdata.service;

import com.test.backend.exception.ResourceNotFoundException;
import com.test.backend.testdata.dto.DatasetRequest;
import com.test.backend.testdata.entity.Dataset;
import com.test.backend.testdata.repository.DatasetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DatasetService {

    private final DatasetRepository datasetRepository;

    public List<Dataset> findByApplication(Long applicationId) {
        return datasetRepository.findByApplicationId(applicationId);
    }

    public Dataset findById(Long id) {
        return datasetRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Dataset", id));
    }

    @Transactional
    public Dataset create(DatasetRequest req) {
        Dataset ds = new Dataset();
        ds.setApplicationId(req.applicationId());
        ds.setDatasetName(req.datasetName());
        ds.setDescription(req.description());
        return datasetRepository.save(ds);
    }

    @Transactional
    public void delete(Long id) {
        if (!datasetRepository.existsById(id)) {
            throw ResourceNotFoundException.of("Dataset", id);
        }
        datasetRepository.deleteById(id);
    }
}
