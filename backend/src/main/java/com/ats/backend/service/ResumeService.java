
package com.ats.backend.service;
import com.ats.backend.dto.ResumeResponse;
import java.util.Arrays;
import com.ats.backend.entity.Resume;
import com.ats.backend.repository.ResumeRepository;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ResumeService {

    private final ResumeRepository resumeRepository;

    public ResumeService(ResumeRepository resumeRepository) {
        this.resumeRepository = resumeRepository;
    }

    public ResumeResponse readResume(MultipartFile file) throws IOException {

        // Read PDF
        PDDocument document = Loader.loadPDF(file.getBytes());
        PDFTextStripper stripper = new PDFTextStripper();
        String text = stripper.getText(document);
        document.close();

        // ATS Calculation
        String lower = text.toLowerCase();

        String[] requiredSkills = {
                "java",
                "spring",
                "spring boot",
                "mysql",
                "html",
                "css",
                "javascript",
                "react",
                "git",
                "github",
                "rest api"
                
        };

        List<String> foundSkills = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();

        int score = 0;

        for (String skill : requiredSkills) {

            if (lower.contains(skill.toLowerCase())) {
                foundSkills.add(skill);
                score += 10;
            } else {
                missingSkills.add(skill);
            }
        }

        if (score > 100) {
            score = 100;
        }

        StringBuilder suggestions = new StringBuilder();

        suggestions.append("===== ATS Resume Report =====\n\n");
        suggestions.append("ATS Score : ").append(score).append("/100\n\n");

        suggestions.append("Skills Found:\n");
        for (String skill : foundSkills) {
            suggestions.append("✔ ").append(skill).append("\n");
        }

        suggestions.append("\nMissing Skills:\n");
        for (String skill : missingSkills) {
            suggestions.append("✘ ").append(skill).append("\n");
        }

        suggestions.append("\nSuggestions:\n");

        if (!missingSkills.isEmpty()) {
            suggestions.append("- Add missing technical skills.\n");
        }

        suggestions.append("- Add 2-3 Projects.\n");
        suggestions.append("- Add GitHub Profile.\n");
        suggestions.append("- Add LinkedIn Profile.\n");
        suggestions.append("- Add Certifications.\n");
        suggestions.append("- Quantify achievements.\n");
        suggestions.append("- Keep resume ATS friendly.\n");

        // Save Resume
        Resume resume = Resume.builder()
                .fileName(file.getOriginalFilename())
                .resumeText(text)
                .atsScore(score)
                .skills(String.join(", ", foundSkills))
                .missingSkills(String.join(", ", missingSkills))
                .suggestions(suggestions.toString())
                .build();

        resumeRepository.save(resume);

return new ResumeResponse(
        score,
        foundSkills,
        missingSkills,
        Arrays.asList(
                "Add missing technical skills",
                "Add 2-3 Projects",
                "Add GitHub Profile",
                "Add LinkedIn Profile",
                "Add Certifications",
                "Keep resume ATS friendly"
        )
);
    }
    public List<Resume> getAllResumes() {
    return resumeRepository.findAll();
}

public Resume getResume(Long id) {
    return resumeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Resume not found"));
}
}

