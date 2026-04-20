package com.example.jobportal.controller;

import com.example.jobportal.entity.ApplicationStatus;
import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.User;
import com.example.jobportal.service.ApplicationService;
import com.example.jobportal.service.JobService;
import com.example.jobportal.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/employer")
public class EmployerController {

    private final UserService userService;
    private final JobService jobService;
    private final ApplicationService applicationService;

    public EmployerController(UserService userService, JobService jobService, ApplicationService applicationService) {
        this.userService = userService;
        this.jobService = jobService;
        this.applicationService = applicationService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        User employer = userService.findByEmail(authentication.getName());
        model.addAttribute("employer", employer);
        model.addAttribute("jobs", jobService.getEmployerJobs(employer));
        model.addAttribute("jobForm", new Job());
        return "employer-dashboard";
    }

    @PostMapping("/jobs")
    public String createJob(Authentication authentication,
                            @Valid @ModelAttribute("jobForm") Job job,
                            BindingResult bindingResult,
                            Model model) {
        User employer = userService.findByEmail(authentication.getName());
        if (bindingResult.hasErrors()) {
            model.addAttribute("employer", employer);
            model.addAttribute("jobs", jobService.getEmployerJobs(employer));
            return "employer-dashboard";
        }
        jobService.createJob(job, employer);
        return "redirect:/employer/dashboard?created";
    }

    @GetMapping("/jobs/{jobId}/edit")
    public String editJobForm(@PathVariable Long jobId, Authentication authentication, Model model) {
        User employer = userService.findByEmail(authentication.getName());
        model.addAttribute("employer", employer);
        model.addAttribute("jobs", jobService.getEmployerJobs(employer));
        model.addAttribute("jobForm", jobService.getJob(jobId));
        model.addAttribute("editing", true);
        return "employer-dashboard";
    }

    @PostMapping("/jobs/{jobId}/update")
    public String updateJob(@PathVariable Long jobId,
                            Authentication authentication,
                            @Valid @ModelAttribute("jobForm") Job job,
                            BindingResult bindingResult,
                            Model model) {
        User employer = userService.findByEmail(authentication.getName());
        if (bindingResult.hasErrors()) {
            model.addAttribute("employer", employer);
            model.addAttribute("jobs", jobService.getEmployerJobs(employer));
            model.addAttribute("editing", true);
            return "employer-dashboard";
        }
        jobService.updateJob(jobId, job, employer);
        return "redirect:/employer/dashboard?updated";
    }

    @PostMapping("/jobs/{jobId}/delete")
    public String deleteJob(@PathVariable Long jobId, Authentication authentication) {
        User employer = userService.findByEmail(authentication.getName());
        jobService.deleteJob(jobId, employer);
        return "redirect:/employer/dashboard?deleted";
    }

    @GetMapping("/jobs/{jobId}/applicants")
    public String applicants(@PathVariable Long jobId, Authentication authentication, Model model) {
        User employer = userService.findByEmail(authentication.getName());
        model.addAttribute("job", jobService.getJob(jobId));
        model.addAttribute("applications", applicationService.getApplicantsForJob(jobId, employer));
        return "applicants";
    }

    @PostMapping("/applications/{applicationId}/status")
    public String updateApplicationStatus(@PathVariable Long applicationId,
                                          @RequestParam ApplicationStatus status,
                                          @RequestParam Long jobId,
                                          Authentication authentication) {
        User employer = userService.findByEmail(authentication.getName());
        applicationService.updateStatus(applicationId, status, employer);
        return "redirect:/employer/jobs/" + jobId + "/applicants";
    }
}
