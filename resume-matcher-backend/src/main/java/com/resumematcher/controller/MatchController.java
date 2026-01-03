package com.resumematcher.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.resumematcher.dto.MatchResponseDTO;
import com.resumematcher.dto.ResumeRequestDTO;
import com.resumematcher.entity.Resume;
import com.resumematcher.service.MatchService;
import com.resumematcher.service.ResumeService;

@RestController
@RequestMapping("/api/match")
@CrossOrigin(origins = "http://localhost:5173")
public class MatchController {

    @Autowired
    private MatchService matchService;

    @Autowired
    private ResumeService resumeService;

    @PostMapping
    public ResponseEntity<MatchResponseDTO> matchResumeToJob(@RequestBody ResumeRequestDTO request) {
        try {
            // Process resume
            Resume resume = resumeService.processResumeText(request.getFileName(), request.getContent());

            // Calculate match
            MatchResponseDTO matchResult = matchService.calculateMatch(
                    resume,
                    request.getJobTitle(),
                    request.getCompany(),
                    request.getJobDescription());

            return ResponseEntity.ok(matchResult);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/resume/{resumeId}")
    public ResponseEntity<MatchResponseDTO> matchExistingResume(
            @PathVariable Long resumeId,
            @RequestBody JobMatchRequest request) {

        Resume resume = resumeService.findById(resumeId);
        if (resume == null) {
            return ResponseEntity.notFound().build();
        }

        MatchResponseDTO matchResult = matchService.calculateMatch(
                resume,
                request.getJobTitle(),
                request.getCompany(),
                request.getJobDescription());

        return ResponseEntity.ok(matchResult);
    }

    public static class JobMatchRequest {
        private String jobTitle;
        private String company;
        private String jobDescription;

        public String getJobTitle() {
            return jobTitle;
        }

        public void setJobTitle(String jobTitle) {
            this.jobTitle = jobTitle;
        }

        public String getCompany() {
            return company;
        }

        public void setCompany(String company) {
            this.company = company;
        }

        public String getJobDescription() {
            return jobDescription;
        }

        public void setJobDescription(String jobDescription) {
            this.jobDescription = jobDescription;
        }
    }
}