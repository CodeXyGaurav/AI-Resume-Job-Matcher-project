package com.resumematcher.dto;

import java.util.List;

public class MatchResponseDTO {

    private Long matchId;
    private Double matchScore;
    private List<String> matchedSkills;
    private List<String> missingSkills;
    private List<String> resumeSkills;
    private List<String> jobRequiredSkills;
    private String jobTitle;
    private String company;

    public MatchResponseDTO() {
    }

    // Getters and Setters
    public Long getMatchId() {
        return matchId;
    }

    public void setMatchId(Long matchId) {
        this.matchId = matchId;
    }

    public Double getMatchScore() {
        return matchScore;
    }

    public void setMatchScore(Double matchScore) {
        this.matchScore = matchScore;
    }

    public List<String> getMatchedSkills() {
        return matchedSkills;
    }

    public void setMatchedSkills(List<String> matchedSkills) {
        this.matchedSkills = matchedSkills;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }

    public List<String> getResumeSkills() {
        return resumeSkills;
    }

    public void setResumeSkills(List<String> resumeSkills) {
        this.resumeSkills = resumeSkills;
    }

    public List<String> getJobRequiredSkills() {
        return jobRequiredSkills;
    }

    public void setJobRequiredSkills(List<String> jobRequiredSkills) {
        this.jobRequiredSkills = jobRequiredSkills;
    }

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
}