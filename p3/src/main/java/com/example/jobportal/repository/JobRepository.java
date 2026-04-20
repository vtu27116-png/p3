package com.example.jobportal.repository;

import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobRepository extends JpaRepository<Job, Long> {

    @Override
    @EntityGraph(attributePaths = "employer")
    Optional<Job> findById(Long id);

    @EntityGraph(attributePaths = "employer")
    List<Job> findByEmployerOrderByCreatedAtDesc(User employer);

    @EntityGraph(attributePaths = "employer")
    List<Job> findByLocationContainingIgnoreCaseAndCategoryContainingIgnoreCaseAndExperienceContainingIgnoreCaseOrderByCreatedAtDesc(
            String location, String category, String experience);
}
