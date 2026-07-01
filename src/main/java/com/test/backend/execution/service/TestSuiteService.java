package com.test.backend.execution.service;

import com.test.backend.exception.ResourceNotFoundException;
import com.test.backend.execution.dto.TestSuiteRequest;
import com.test.backend.execution.entity.TestSuite;
import com.test.backend.execution.entity.TestSuiteScenario;
import com.test.backend.execution.repository.TestSuiteRepository;
import com.test.backend.execution.repository.TestSuiteScenarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TestSuiteService {

    private final TestSuiteRepository testSuiteRepository;
    private final TestSuiteScenarioRepository testSuiteScenarioRepository;

    public List<TestSuite> findByApplication(Long applicationId) {
        return testSuiteRepository.findByApplicationId(applicationId);
    }

    public TestSuite findById(Long id) {
        return testSuiteRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("TestSuite", id));
    }

    public List<TestSuiteScenario> scenariosOf(Long suiteId) {
        return testSuiteScenarioRepository.findById_SuiteId(suiteId);
    }

    @Transactional
    public TestSuite create(TestSuiteRequest req) {
        TestSuite suite = new TestSuite();
        suite.setApplicationId(req.applicationId());
        suite.setSuiteName(req.suiteName());
        suite.setDescription(req.description());
        suite = testSuiteRepository.save(suite);

        if (req.scenarioIds() != null) {
            for (Long scenarioId : req.scenarioIds()) {
                testSuiteScenarioRepository.save(new TestSuiteScenario(suite.getSuiteId(), scenarioId));
            }
        }
        return suite;
    }

    @Transactional
    public void delete(Long id) {
        if (!testSuiteRepository.existsById(id)) {
            throw ResourceNotFoundException.of("TestSuite", id);
        }
        testSuiteRepository.deleteById(id);
    }
}
