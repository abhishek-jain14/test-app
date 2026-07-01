package com.test.backend.flow.service;

import com.test.backend.exception.ResourceNotFoundException;
import com.test.backend.flow.dto.FlowStepFieldRequest;
import com.test.backend.flow.dto.FlowStepMappingRequest;
import com.test.backend.flow.dto.FlowStepRequest;
import com.test.backend.flow.entity.FlowStep;
import com.test.backend.flow.entity.FlowStepField;
import com.test.backend.flow.entity.FlowStepMapping;
import com.test.backend.flow.repository.FlowStepFieldRepository;
import com.test.backend.flow.repository.FlowStepMappingRepository;
import com.test.backend.flow.repository.FlowStepRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FlowStepService {

    private final FlowStepRepository flowStepRepository;
    private final FlowStepFieldRepository flowStepFieldRepository;
    private final FlowStepMappingRepository flowStepMappingRepository;
    private final TestFlowService testFlowService;

    public List<FlowStep> findByFlow(Long flowId) {
        return flowStepRepository.findByFlowIdOrderByStepOrder(flowId);
    }

    public List<FlowStepField> fieldsOf(Long flowStepId) {
        return flowStepFieldRepository.findByFlowStepId(flowStepId);
    }

    public List<FlowStepMapping> mappingsOf(Long flowStepId) {
        return flowStepMappingRepository.findByFlowStepId(flowStepId);
    }

    @Transactional
    public FlowStep addStep(Long flowId, FlowStepRequest req) {
        testFlowService.findById(flowId); // 404s if flow missing

        FlowStep step = new FlowStep();
        step.setFlowId(flowId);
        step.setScenarioId(req.scenarioId());
        step.setStepOrder(req.stepOrder());
        if (req.runCondition() != null) step.setRunCondition(req.runCondition());
        step = flowStepRepository.save(step);

        if (req.fields() != null) {
            for (FlowStepFieldRequest f : req.fields()) {
                FlowStepField sf = new FlowStepField();
                sf.setFlowStepId(step.getFlowStepId());
                sf.setFieldName(f.fieldName());
                sf.setFieldType(f.fieldType());
                sf.setDirection(f.direction());
                sf.setDefaultValue(f.defaultValue());
                flowStepFieldRepository.save(sf);
            }
        }

        if (req.mappings() != null) {
            for (FlowStepMappingRequest m : req.mappings()) {
                FlowStepMapping mapping = new FlowStepMapping();
                mapping.setFlowStepId(step.getFlowStepId());
                mapping.setTargetField(m.targetField());
                mapping.setSourceType(m.sourceType());
                mapping.setSourceFlowStepId(m.sourceFlowStepId());
                mapping.setSourceField(m.sourceField());
                mapping.setStaticValue(m.staticValue());
                flowStepMappingRepository.save(mapping);
            }
        }

        return step;
    }

    @Transactional
    public void deleteStep(Long flowStepId) {
        if (!flowStepRepository.existsById(flowStepId)) {
            throw ResourceNotFoundException.of("FlowStep", flowStepId);
        }
        flowStepRepository.deleteById(flowStepId);
    }
}
