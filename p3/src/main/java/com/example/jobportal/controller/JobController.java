package com.example.jobportal.controller;

import com.example.jobportal.service.JobService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("/jobs")
    public String jobList(@RequestParam(defaultValue = "") String location,
                          @RequestParam(defaultValue = "") String category,
                          @RequestParam(defaultValue = "") String experience,
                          Model model) {
        model.addAttribute("jobs", jobService.getAllJobs(location, category, experience));
        model.addAttribute("location", location);
        model.addAttribute("category", category);
        model.addAttribute("experience", experience);
        return "job-list";
    }

    @GetMapping("/jobs/{id}")
    public String jobDetails(@PathVariable Long id, Model model) {
        model.addAttribute("job", jobService.getJob(id));
        return "job-details";
    }
}
