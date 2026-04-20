package com.example.jobportal.controller;

import com.example.jobportal.entity.ProfileUpdateForm;
import com.example.jobportal.entity.User;
import com.example.jobportal.service.ApplicationService;
import com.example.jobportal.service.FileStorageService;
import com.example.jobportal.service.JobService;
import com.example.jobportal.service.UserService;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class StudentController {

    private final UserService userService;
    private final ApplicationService applicationService;
    private final JobService jobService;
    private final FileStorageService fileStorageService;

    public StudentController(UserService userService,
                             ApplicationService applicationService,
                             JobService jobService,
                             FileStorageService fileStorageService) {
        this.userService = userService;
        this.applicationService = applicationService;
        this.jobService = jobService;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping("/student/dashboard")
    public String studentDashboard(Authentication authentication, Model model) {
        User user = userService.findByEmail(authentication.getName());
        model.addAttribute("user", user);
        model.addAttribute("profileForm", ProfileUpdateForm.fromUser(user));
        model.addAttribute("applications", applicationService.getStudentApplications(user));
        model.addAttribute("recentJobs", jobService.getAllJobs("", "", ""));
        return "dashboard";
    }

    @PostMapping("/student/profile")
    public String updateProfile(Authentication authentication,
                                @Valid @ModelAttribute("profileForm") ProfileUpdateForm profileForm,
                                BindingResult bindingResult,
                                @RequestParam(value = "resumeFile", required = false) MultipartFile resumeFile,
                                Model model) {
        User currentUser = userService.findByEmail(authentication.getName());
        if (bindingResult.hasErrors()) {
            model.addAttribute("user", currentUser);
            model.addAttribute("applications", applicationService.getStudentApplications(currentUser));
            model.addAttribute("recentJobs", jobService.getAllJobs("", "", ""));
            return "dashboard";
        }
        userService.updateProfile(authentication.getName(), profileForm, resumeFile);
        return "redirect:/student/dashboard?updated";
    }

    @GetMapping("/apply/{jobId}")
    public String applyJobForm(@PathVariable Long jobId, Model model) {
        model.addAttribute("job", jobService.getJob(jobId));
        return "apply-job";
    }

    @PostMapping("/apply/{jobId}")
    public String applyForJob(@PathVariable Long jobId, Authentication authentication) {
        User student = userService.findByEmail(authentication.getName());
        applicationService.applyForJob(jobId, student);
        return "redirect:/student/dashboard?applied";
    }

    @GetMapping("/resumes/{filename:.+}")
    public ResponseEntity<Resource> downloadResume(@PathVariable String filename) {
        Resource resource = fileStorageService.loadAsResource(filename);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }
}
