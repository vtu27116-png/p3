package com.example.jobportal.controller.api;

import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.ApplicationStatus;
import com.example.jobportal.entity.User;
import com.example.jobportal.service.ApplicationService;
import com.example.jobportal.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class ApplicationRestController {

    private final ApplicationService applicationService;
    private final UserService userService;

    public ApplicationRestController(ApplicationService applicationService, UserService userService) {
        this.applicationService = applicationService;
        this.userService = userService;
    }

    @PostMapping("/jobs/{jobId}")
    public Application apply(@PathVariable Long jobId, Authentication authentication) {
        User student = userService.findByEmail(authentication.getName());
        return applicationService.applyForJob(jobId, student);
    }

    @GetMapping("/me")
    public List<Application> myApplications(Authentication authentication) {
        User student = userService.findByEmail(authentication.getName());
        return applicationService.getStudentApplications(student);
    }

    @PostMapping("/{applicationId}/status")
    public Application updateStatus(@PathVariable Long applicationId,
                                    @RequestBody Map<String, String> request,
                                    Authentication authentication) {
        User employer = userService.findByEmail(authentication.getName());
        ApplicationStatus status = ApplicationStatus.valueOf(request.get("status"));
        return applicationService.updateStatus(applicationId, status, employer);
    }
}
