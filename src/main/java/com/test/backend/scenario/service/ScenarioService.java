package com.test.backend.scenario.service;

import com.test.backend.application.entity.Endpoint;
import com.test.backend.application.repository.EndpointRepository;
import com.test.backend.exception.ResourceNotFoundException;
import com.test.backend.scenario.dto.ScenarioFieldRequest;
import com.test.backend.scenario.dto.ScenarioRequest;
import com.test.backend.scenario.dto.ScenarioValidationRequest;
import com.test.backend.scenario.entity.Scenario;
import com.test.backend.scenario.entity.ScenarioField;
import com.test.backend.scenario.entity.ScenarioValidation;
import com.test.backend.scenario.repository.ScenarioFieldRepository;
import com.test.backend.scenario.repository.ScenarioRepository;
import com.test.backend.scenario.repository.ScenarioValidationRepository;
import com.test.backend.scenario.util.GherkinGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ScenarioService {

    private final ScenarioRepository scenarioRepository;
    private final ScenarioFieldRepository scenarioFieldRepository;
    private final ScenarioValidationRepository scenarioValidationRepository;
    private final FeatureFileService featureFileService;
    // Direct repository call into the application package — legal within a single
    // modular-monolith app. If this ever splits into microservices, replace with
    // a REST/Feign call and drop the physical FK on scenarios.endpoint_id.
    private final EndpointRepository endpointRepository;

    public List<Scenario> findByFeatureFile(Long featureFileId) {
        return scenarioRepository.findByFeatureFileId(featureFileId);
    }

    public Scenario findById(Long id) {
        return scenarioRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Scenario", id));
    }

    public List<ScenarioField> fieldsOf(Long scenarioId) {
        return scenarioFieldRepository.findByScenarioIdOrderByDisplayOrder(scenarioId);
    }

    public List<ScenarioValidation> validationsOf(Long scenarioId) {
        return scenarioValidationRepository.findByScenarioIdOrderByDisplayOrder(scenarioId);
    }

    @Transactional
    public Scenario create(ScenarioRequest req) {
        // ensure the feature file exists before linking
        featureFileService.findById(req.featureFileId());

        Scenario scenario = new Scenario();
        scenario.setFeatureFileId(req.featureFileId());
        scenario.setEndpointId(req.endpointId());
        scenario.setDatasetId(req.datasetId());
        scenario.setName(req.name());
        if (req.scenarioType() != null) scenario.setScenarioType(req.scenarioType());
        if (req.source() != null) scenario.setSource(req.source());
        scenario.setDescription(req.description());
        scenario.setExpectedStatusCode(req.expectedStatusCode());
        scenario.setJiraTicketKey(req.jiraTicketKey());
        scenario.setCreatedBy(req.createdBy());
        scenario = scenarioRepository.save(scenario);

        if (req.fields() != null) {
            for (ScenarioFieldRequest f : req.fields()) {
                ScenarioField sf = new ScenarioField();
                sf.setScenarioId(scenario.getScenarioId());
                sf.setFieldName(f.fieldName());
                sf.setFieldType(f.fieldType());
                sf.setIsMandatory(f.mandatory() ? 1 : 0);
                sf.setIsIncluded(f.included() ? 1 : 0);
                sf.setDefaultValue(f.defaultValue());
                sf.setDisplayOrder(f.displayOrder());
                scenarioFieldRepository.save(sf);
            }
        }

        if (req.validations() != null) {
            for (ScenarioValidationRequest v : req.validations()) {
                ScenarioValidation sv = new ScenarioValidation();
                sv.setScenarioId(scenario.getScenarioId());
                sv.setSourceType(v.sourceType());
                sv.setFieldName(v.fieldName());
                sv.setDbTableName(v.dbTableName());
                sv.setDbColumnName(v.dbColumnName());
                sv.setExpectedValue(v.expectedValue());
                sv.setDisplayOrder(v.displayOrder());
                scenarioValidationRepository.save(sv);
            }
        }

        return scenario;
    }

    // Renders and persists the Gherkin block onto the scenario.
    @Transactional
    public Scenario generateGherkin(Long scenarioId, String featureName, String linkedDatasetName) {
        Scenario scenario = findById(scenarioId);
        String method = "GET";
        String path = "/";
        if (scenario.getEndpointId() != null) {
            Optional<Endpoint> ep = endpointRepository.findById(scenario.getEndpointId());
            if (ep.isPresent()) {
                method = ep.get().getHttpMethod();
                path = ep.get().getPath();
            }
        }
        String gherkin = GherkinGenerator.generate(
                featureName, scenario, method, path,
                fieldsOf(scenarioId), validationsOf(scenarioId), linkedDatasetName);
        scenario.setGherkinText(gherkin);
        scenario.setStatus("READY");
        return scenarioRepository.save(scenario);
    }

    @Transactional
    public void delete(Long id) {
        if (!scenarioRepository.existsById(id)) {
            throw ResourceNotFoundException.of("Scenario", id);
        }
        scenarioRepository.deleteById(id);
    }
}
