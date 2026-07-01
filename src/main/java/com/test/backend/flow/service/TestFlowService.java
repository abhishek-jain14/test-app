package com.test.backend.flow.service;

import com.test.backend.exception.ResourceNotFoundException;
import com.test.backend.flow.dto.TestFlowRequest;
import com.test.backend.flow.entity.TestFlow;
import com.test.backend.flow.repository.TestFlowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TestFlowService {

    private final TestFlowRepository testFlowRepository;

    public List<TestFlow> findByApplication(Long applicationId) {
        return testFlowRepository.findByApplicationId(applicationId);
    }

    public TestFlow findById(Long id) {
        return testFlowRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("TestFlow", id));
    }

    @Transactional
    public TestFlow create(TestFlowRequest req) {
        TestFlow flow = new TestFlow();
        flow.setApplicationId(req.applicationId());
        flow.setFlowName(req.flowName());
        flow.setDescription(req.description());
        return testFlowRepository.save(flow);
    }

    @Transactional
    public void delete(Long id) {
        if (!testFlowRepository.existsById(id)) {
            throw ResourceNotFoundException.of("TestFlow", id);
        }
        testFlowRepository.deleteById(id);
    }
}
