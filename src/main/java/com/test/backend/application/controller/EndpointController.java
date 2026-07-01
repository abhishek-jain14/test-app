package com.test.backend.application.controller;

import com.test.backend.application.dto.EndpointRequest;
import com.test.backend.application.entity.Endpoint;
import com.test.backend.application.service.EndpointService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/endpoints")
@RequiredArgsConstructor
public class EndpointController {

    private final EndpointService endpointService;

    @GetMapping
    public List<Endpoint> findByApplication(@RequestParam Long applicationId) {
        return endpointService.findByApplication(applicationId);
    }

    @GetMapping("/{id}")
    public Endpoint findById(@PathVariable Long id) {
        return endpointService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Endpoint> create(@Valid @RequestBody EndpointRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(endpointService.create(req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        endpointService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
