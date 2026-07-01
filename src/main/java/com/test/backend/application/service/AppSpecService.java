package com.test.backend.application.service;

import com.test.backend.application.entity.AppSpec;
import com.test.backend.application.repository.AppSpecRepository;
import com.test.backend.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AppSpecService {

    private final AppSpecRepository appSpecRepository;

    // Local disk storage for this skeleton; swap for S3/GCS/Blob storage in production.
    private static final Path STORAGE_ROOT = Path.of("/tmp/qagenie-specs");

    public List<AppSpec> findByApplication(Long applicationId) {
        return appSpecRepository.findByApplicationId(applicationId);
    }

    public AppSpec findById(Long id) {
        return appSpecRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("AppSpec", id));
    }

    @Transactional
    public AppSpec upload(Long applicationId, String specType, MultipartFile file) {
        try {
            Files.createDirectories(STORAGE_ROOT);
            String storedName = UUID.randomUUID() + "-" + file.getOriginalFilename();
            Path target = STORAGE_ROOT.resolve(storedName);
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

            AppSpec spec = new AppSpec();
            spec.setApplicationId(applicationId);
            spec.setSpecType(specType);
            spec.setFileName(file.getOriginalFilename());
            spec.setFilePath(target.toString());
            spec.setParseStatus("PENDING");
            return appSpecRepository.save(spec);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to store spec file", e);
        }
    }

    @Transactional
    public AppSpec markParsed(Long id) {
        AppSpec spec = findById(id);
        spec.setParseStatus("PARSED");
        return appSpecRepository.save(spec);
    }

    @Transactional
    public AppSpec markFailed(Long id, String error) {
        AppSpec spec = findById(id);
        spec.setParseStatus("FAILED");
        spec.setParseError(error);
        return appSpecRepository.save(spec);
    }
}
