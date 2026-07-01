package com.test.backend.testdata.service;

import com.test.backend.exception.ResourceNotFoundException;
import com.test.backend.testdata.dto.DatasetRecordRequest;
import com.test.backend.testdata.entity.DatasetRecord;
import com.test.backend.testdata.repository.DatasetRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DatasetRecordService {

    private final DatasetRecordRepository datasetRecordRepository;
    private final DatasetService datasetService;

    public List<DatasetRecord> findByDataset(Long datasetId) {
        return datasetRecordRepository.findByDatasetId(datasetId);
    }

    @Transactional
    public DatasetRecord create(DatasetRecordRequest req) {
        datasetService.findById(req.datasetId()); // 404s if dataset missing
        DatasetRecord record = new DatasetRecord();
        record.setDatasetId(req.datasetId());
        record.setRecordName(req.recordName());
        if (req.recordStatus() != null) record.setRecordStatus(req.recordStatus());
        record.setFieldValues(req.fieldValuesJson());
        return datasetRecordRepository.save(record);
    }

    @Transactional
    public void delete(Long id) {
        if (!datasetRecordRepository.existsById(id)) {
            throw ResourceNotFoundException.of("DatasetRecord", id);
        }
        datasetRecordRepository.deleteById(id);
    }
}
