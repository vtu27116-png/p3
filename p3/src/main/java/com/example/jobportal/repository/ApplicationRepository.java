package com.example.jobportal.repository;

import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    @Override
    @EntityGraph(attributePaths = {"student", "job", "job.employer"})
    Optional<Application> findById(Long id);

    @EntityGraph(attributePaths = {"student", "job", "job.employer"})
    List<Application> findByStudentOrderByAppliedAtDesc(User student);

    @EntityGraph(attributePaths = {"student", "job", "job.employer"})
    List<Application> findByJobOrderByAppliedAtDesc(Job job);

    @EntityGraph(attributePaths = {"student", "job", "job.employer"})
    Optional<Application> findByStudentAndJob(User student, Job job);
}
