package com.resumematcher.service;

import java.io.IOException;
import java.util.List;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.resumematcher.entity.Resume;
import com.resumematcher.repository.ResumeRepository;

@Service
public class ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private SkillExtractionService skillExtractionService;

    public Resume processResumeFile(MultipartFile file) throws IOException {
        String content = extractTextFromPDF(file);
        List<String> skills = skillExtractionService.extractSkills(content);

        Resume resume = new Resume();
        resume.setFileName(file.getOriginalFilename());
        resume.setContent(content);
        resume.setExtractedSkills(skills);

        return resumeRepository.save(resume);
    }

    public Resume processResumeText(String fileName, String content) {
        List<String> skills = skillExtractionService.extractSkills(content);

        Resume resume = new Resume();
        resume.setFileName(fileName);
        resume.setContent(content);
        resume.setExtractedSkills(skills);

        return resumeRepository.save(resume);
    }

    private String extractTextFromPDF(MultipartFile file) throws IOException {
        try (PDDocument document = PDDocument.load(file.getInputStream())) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        }
    }

    public Resume findById(Long id) {
        return resumeRepository.findById(id).orElse(null);
    }
}