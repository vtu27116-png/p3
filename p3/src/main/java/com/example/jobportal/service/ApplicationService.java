package com.example.jobportal.service;

import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.ApplicationStatus;
import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.Role;
import com.example.jobportal.entity.User;
import com.example.jobportal.exception.IllegalOperationException;
import com.example.jobportal.exception.ResourceNotFoundException;
import com.example.jobportal.repository.ApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobService jobService;

    public ApplicationService(ApplicationRepository applicationRepository, JobService jobService) {
        this.applicationRepository = applicationRepository;
        this.jobService = jobService;
    }

    public Application applyForJob(Long jobId, User student) {
        if (student.getRole() != Role.ROLE_STUDENT) {
            throw new IllegalOperationException("Only students can apply for jobs.");
        }

        Job job = jobService.getJob(jobId);
        applicationRepository.findByStudentAndJob(student, job).ifPresent(existing -> {
            throw new IllegalOperationException("You have already applied for this job.");
        });

        Application application = new Application();
        application.setStudent(student);
        application.setJob(job);
        application.setStatus(ApplicationStatus.APPLIED);
        return applicationRepository.save(application);
    }

    @Transactional(readOnly = true)
    public List<Application> getStudentApplications(User student) {
        return applicationRepository.findByStudentOrderByAppliedAtDesc(student);
    }

    @Transactional(readOnly = true)
    public List<Application> getApplicantsForJob(Long jobId, User employer) {
        Job job = jobService.getJob(jobId);
        if (!job.getEmployer().getId().equals(employer.getId())) {
            throw new IllegalOperationException("You are not allowed to view applicants for this job.");
        }
        return applicationRepository.findByJobOrderByAppliedAtDesc(job);
    }

    public Application updateStatus(Long applicationId, ApplicationStatus status, User employer) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found."));

        if (!application.getJob().getEmployer().getId().equals(employer.getId())) {
            throw new IllegalOperationException("You are not allowed to update this application.");
        }

        application.setStatus(status);
        return applicationRepository.save(application);
    }
}
