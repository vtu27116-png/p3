package com.example.jobportal;

import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.ApplicationStatus;
import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.Role;
import com.example.jobportal.entity.User;
import com.example.jobportal.repository.ApplicationRepository;
import com.example.jobportal.repository.JobRepository;
import com.example.jobportal.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
class JobPortalViewIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    @BeforeEach
    void setUp() {
        applicationRepository.deleteAll();
        jobRepository.deleteAll();
        userRepository.deleteAll();
    }

    @Test
    void studentDashboardRendersAfterApplyingForJob() throws Exception {
        User employer = saveUser("Portal Employer", "employer@test.com", Role.ROLE_EMPLOYER);
        User student = saveUser("Portal Student", "student@test.com", Role.ROLE_STUDENT);
        Job job = saveJob(employer, "QA Backend Role");

        mockMvc.perform(post("/apply/{jobId}", job.getId())
                        .with(user(student.getEmail()).roles("STUDENT"))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/student/dashboard?applied"));

        mockMvc.perform(get("/student/dashboard")
                        .with(user(student.getEmail()).roles("STUDENT")))
                .andExpect(status().isOk())
                .andExpect(view().name("dashboard"))
                .andExpect(content().string(containsString("QA Backend Role")))
                .andExpect(content().string(containsString("Portal Employer")))
                .andExpect(content().string(containsString("APPLIED")));
    }

    @Test
    void employerApplicantsPageRendersStudentApplications() throws Exception {
        User employer = saveUser("Hiring Lead", "hiring@test.com", Role.ROLE_EMPLOYER);
        User student = saveUser("Asha Candidate", "asha@test.com", Role.ROLE_STUDENT);
        Job job = saveJob(employer, "Frontend Engineer");

        Application application = new Application();
        application.setStudent(student);
        application.setJob(job);
        application.setStatus(ApplicationStatus.SHORTLISTED);
        applicationRepository.save(application);

        mockMvc.perform(get("/employer/jobs/{jobId}/applicants", job.getId())
                        .with(user(employer.getEmail()).roles("EMPLOYER")))
                .andExpect(status().isOk())
                .andExpect(view().name("applicants"))
                .andExpect(content().string(containsString("Asha Candidate")))
                .andExpect(content().string(containsString("asha@test.com")))
                .andExpect(content().string(containsString("SHORTLISTED")));
    }

    private User saveUser(String name, String email, Role role) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword("password");
        user.setRole(role);
        user.setLocation("Bangalore");
        user.setExperience("2 years");
        user.setSkills("Java, Spring Boot");
        return userRepository.save(user);
    }

    private Job saveJob(User employer, String title) {
        Job job = new Job();
        job.setTitle(title);
        job.setDescription("Build and ship features for the job portal platform.");
        job.setSkills("Java, Spring Boot, SQL");
        job.setCategory("Engineering");
        job.setSalary(new BigDecimal("850000.00"));
        job.setLocation("Bangalore");
        job.setExperience("2-4 years");
        job.setEmployer(employer);
        return jobRepository.save(job);
    }
}
