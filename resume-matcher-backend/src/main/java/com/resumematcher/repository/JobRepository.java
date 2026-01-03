package com.resumematcher.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.resumematcher.entity.JobDescription;

@Repository
public interface JobRepository extends JpaRepository<JobDescription, Long> {
}