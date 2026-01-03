package com.resumematcher.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.resumematcher.entity.Resume;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long> {
}