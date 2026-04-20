package com.example.jobportal.service;

import com.example.jobportal.entity.Role;
import com.example.jobportal.entity.ProfileUpdateForm;
import com.example.jobportal.entity.User;
import com.example.jobportal.exception.IllegalOperationException;
import com.example.jobportal.exception.ResourceNotFoundException;
import com.example.jobportal.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final FileStorageService fileStorageService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, FileStorageService fileStorageService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.fileStorageService = fileStorageService;
    }

    public User register(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalOperationException("Email is already registered.");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getRole() == null) {
            user.setRole(Role.ROLE_STUDENT);
        }
        return userRepository.save(user);
    }

    public User updateProfile(String email, ProfileUpdateForm formUser, MultipartFile resumeFile) {
        User existingUser = findByEmail(email);
        existingUser.setName(formUser.getName());
        existingUser.setSkills(formUser.getSkills());
        existingUser.setExperience(formUser.getExperience());
        existingUser.setLocation(formUser.getLocation());

        if (resumeFile != null && !resumeFile.isEmpty()) {
            String path = fileStorageService.storeResume(resumeFile, existingUser.getEmail());
            existingUser.setResumePath(path);
        }

        return userRepository.save(existingUser);
    }

    @Transactional(readOnly = true)
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found."));
    }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found."));
    }

    @Transactional(readOnly = true)
    public String extractResumeFilename(User user) {
        if (!StringUtils.hasText(user.getResumePath())) {
            throw new ResourceNotFoundException("Resume not uploaded.");
        }
        return fileStorageService.extractFilename(user.getResumePath());
    }
}
