package com.resumematcher.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resumematcher.dto.MatchResponseDTO;
import com.resumematcher.entity.JobDescription;
import com.resumematcher.entity.MatchResult;
import com.resumematcher.entity.Resume;
import com.resumematcher.repository.JobRepository;

@Service
public class MatchService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private SkillExtractionService skillExtractionService;

    public MatchResponseDTO calculateMatch(Resume resume, String jobTitle, String company, String jobDescriptionText) {
        // Create and save job description
        JobDescription jobDescription = new JobDescription();
        jobDescription.setTitle(jobTitle);
        jobDescription.setCompany(company);
        jobDescription.setDescription(jobDescriptionText);

        List<String> jobSkills = skillExtractionService.extractSkills(jobDescriptionText);
        jobDescription.setRequiredSkills(jobSkills);
        jobDescription = jobRepository.save(jobDescription);

        // Calculate match
        List<String> resumeSkills = resume.getExtractedSkills();

        Set<String> resumeSkillsSet = new HashSet<>();
        for (String skill : resumeSkills) {
            resumeSkillsSet.add(skill.toLowerCase());
        }

        List<String> matchedSkills = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();

        for (String jobSkill : jobSkills) {
            if (resumeSkillsSet.contains(jobSkill.toLowerCase())) {
                matchedSkills.add(jobSkill);
            } else {
                missingSkills.add(jobSkill);
            }
        }

        double matchScore = jobSkills.isEmpty() ? 0.0 : (double) matchedSkills.size() / jobSkills.size() * 100;

        // Create response DTO
        MatchResponseDTO response = new MatchResponseDTO();
        response.setMatchScore(matchScore);
        response.setMatchedSkills(matchedSkills);
        response.setMissingSkills(missingSkills);
        response.setResumeSkills(resumeSkills);
        response.setJobRequiredSkills(jobSkills);
        response.setJobTitle(jobTitle);
        response.setCompany(company);

        // Save match result
        MatchResult matchResult = new MatchResult();
        matchResult.setResume(resume);
        matchResult.setJobDescription(jobDescription);
        matchResult.setMatchScore(matchScore);
        matchResult.setMatchedSkills(matchedSkills);
        matchResult.setMissingSkills(missingSkills);

        // Note: You would need a MatchResultRepository to save this
        // For now, we'll just set the ID in the response
        response.setMatchId(System.currentTimeMillis()); // Temporary ID

        return response;
    }
}