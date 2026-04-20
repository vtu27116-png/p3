package com.example.jobportal.controller.api;

import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.User;
import com.example.jobportal.service.JobService;
import com.example.jobportal.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobRestController {

    private final JobService jobService;
    private final UserService userService;

    public JobRestController(JobService jobService, UserService userService) {
        this.jobService = jobService;
        this.userService = userService;
    }

    @GetMapping
    public List<Job> getJobs(@RequestParam(defaultValue = "") String location,
                             @RequestParam(defaultValue = "") String category,
                             @RequestParam(defaultValue = "") String experience) {
        return jobService.getAllJobs(location, category, experience);
    }

    @GetMapping("/{id}")
    public Job getJob(@PathVariable Long id) {
        return jobService.getJob(id);
    }

    @PostMapping
    public Job createJob(@Valid @RequestBody Job job, Authentication authentication) {
        User employer = userService.findByEmail(authentication.getName());
        return jobService.createJob(job, employer);
    }

    @PutMapping("/{id}")
    public Job updateJob(@PathVariable Long id, @Valid @RequestBody Job job, Authentication authentication) {
        User employer = userService.findByEmail(authentication.getName());
        return jobService.updateJob(id, job, employer);
    }
}
