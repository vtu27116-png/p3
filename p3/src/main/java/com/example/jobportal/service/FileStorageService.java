package com.example.jobportal.service;

import com.example.jobportal.exception.IllegalOperationException;
import com.example.jobportal.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Set;
import java.util.Objects;
import java.util.UUID;

@Service
public class FileStorageService {

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of(".pdf", ".doc", ".docx");
    private final Path uploadPath;

    public FileStorageService(@Value("${app.upload.dir:uploads/resumes}") String uploadDir) {
        this.uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.uploadPath);
        } catch (IOException ex) {
            throw new IllegalOperationException("Could not create upload directory.");
        }
    }

    public String storeResume(MultipartFile file, String email) {
        try {
            String originalFilename = StringUtils.cleanPath(Objects.requireNonNull(file.getOriginalFilename()));
            String extension = "";
            int extensionIndex = originalFilename.lastIndexOf('.');
            if (extensionIndex >= 0) {
                extension = originalFilename.substring(extensionIndex).toLowerCase();
            }
            if (!ALLOWED_EXTENSIONS.contains(extension)) {
                throw new IllegalOperationException("Only PDF, DOC, and DOCX resumes are allowed.");
            }
            String generatedName = email.replace("@", "_at_") + "_" + UUID.randomUUID() + extension;
            Path target = uploadPath.resolve(generatedName);
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
            return target.toString();
        } catch (IOException ex) {
            throw new IllegalOperationException("Failed to store resume file.");
        }
    }

    public Resource loadAsResource(String filename) {
        try {
            Path file = uploadPath.resolve(filename).normalize();
            if (!file.startsWith(uploadPath)) {
                throw new IllegalOperationException("Invalid resume path.");
            }
            Resource resource = new UrlResource(file.toUri());
            if (resource.exists()) {
                return resource;
            }
            throw new ResourceNotFoundException("Resume file not found.");
        } catch (MalformedURLException ex) {
            throw new ResourceNotFoundException("Resume file not found.");
        }
    }

    public String extractFilename(String fullPath) {
        return Paths.get(fullPath).getFileName().toString();
    }
}
