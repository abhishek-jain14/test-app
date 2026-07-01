package com.test.backend.application.controller;

import com.test.backend.application.entity.AppSpec;
import com.test.backend.application.service.AppSpecService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/specs")
@RequiredArgsConstructor
public class AppSpecController {

    private final AppSpecService appSpecService;

    @GetMapping
    public List<AppSpec> findByApplication(@RequestParam Long applicationId) {
        return appSpecService.findByApplication(applicationId);
    }

    @GetMapping("/{id}")
    public AppSpec findById(@PathVariable Long id) {
        return appSpecService.findById(id);
    }

    // Onboarding entry point: user uploads a swagger/DOM/graphql/raml file for an application.
    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<AppSpec> upload(@RequestParam Long applicationId,
                                           @RequestParam String specType,
                                           @RequestParam MultipartFile file) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(appSpecService.upload(applicationId, specType, file));
    }

    @PostMapping("/{id}/mark-parsed")
    public AppSpec markParsed(@PathVariable Long id) {
        return appSpecService.markParsed(id);
    }

    @PostMapping("/{id}/mark-failed")
    public AppSpec markFailed(@PathVariable Long id, @RequestParam String error) {
        return appSpecService.markFailed(id, error);
    }
}
