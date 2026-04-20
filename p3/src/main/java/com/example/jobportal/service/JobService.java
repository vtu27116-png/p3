package com.example.jobportal.service;

import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.User;
import com.example.jobportal.exception.IllegalOperationException;
import com.example.jobportal.exception.ResourceNotFoundException;
import com.example.jobportal.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@Transactional
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job createJob(Job job, User employer) {
        job.setEmployer(employer);
        return jobRepository.save(job);
    }

    public Job updateJob(Long jobId, Job updatedJob, User employer) {
        Job existingJob = getJob(jobId);
        validateOwnership(existingJob, employer);
        existingJob.setTitle(updatedJob.getTitle());
        existingJob.setDescription(updatedJob.getDescription());
        existingJob.setSkills(updatedJob.getSkills());
        existingJob.setCategory(updatedJob.getCategory());
        existingJob.setSalary(updatedJob.getSalary());
        existingJob.setLocation(updatedJob.getLocation());
        existingJob.setExperience(updatedJob.getExperience());
        return jobRepository.save(existingJob);
    }

    public void deleteJob(Long jobId, User employer) {
        Job job = getJob(jobId);
        validateOwnership(job, employer);
        jobRepository.delete(job);
    }

    @Transactional(readOnly = true)
    public Job getJob(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found."));
    }

    @Transactional(readOnly = true)
    public List<Job> getAllJobs(String location, String category, String experience) {
        String locationFilter = StringUtils.hasText(location) ? location : "";
        String categoryFilter = StringUtils.hasText(category) ? category : "";
        String experienceFilter = StringUtils.hasText(experience) ? experience : "";
        return jobRepository.findByLocationContainingIgnoreCaseAndCategoryContainingIgnoreCaseAndExperienceContainingIgnoreCaseOrderByCreatedAtDesc(
                locationFilter, categoryFilter, experienceFilter);
    }

    @Transactional(readOnly = true)
    public List<Job> getEmployerJobs(User employer) {
        return jobRepository.findByEmployerOrderByCreatedAtDesc(employer);
    }

    private void validateOwnership(Job job, User employer) {
        if (!job.getEmployer().getId().equals(employer.getId())) {
            throw new IllegalOperationException("You are not allowed to modify this job.");
        }
    }
}
