package com.test.backend.application.service;

import com.test.backend.application.dto.EndpointRequest;
import com.test.backend.application.entity.Endpoint;
import com.test.backend.application.repository.EndpointRepository;
import com.test.backend.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EndpointService {

    private final EndpointRepository endpointRepository;

    public List<Endpoint> findByApplication(Long applicationId) {
        return endpointRepository.findByApplicationId(applicationId);
    }

    public Endpoint findById(Long id) {
        return endpointRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Endpoint", id));
    }

    @Transactional
    public Endpoint create(EndpointRequest req) {
        Endpoint ep = new Endpoint();
        ep.setApplicationId(req.applicationId());
        ep.setSpecId(req.specId());
        ep.setHttpMethod(req.httpMethod());
        ep.setPath(req.path());
        ep.setSummary(req.summary());
        ep.setRequestSchema(req.requestSchema());
        ep.setResponseSchema(req.responseSchema());
        ep.setTags(req.tags());
        return endpointRepository.save(ep);
    }

    @Transactional
    public void delete(Long id) {
        if (!endpointRepository.existsById(id)) {
            throw ResourceNotFoundException.of("Endpoint", id);
        }
        endpointRepository.deleteById(id);
    }
}
