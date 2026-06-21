package com.ats.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "resumes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String resumeText;

    // ATS Score
    private Integer atsScore;

    // Skills found in resume
    @Column(columnDefinition = "TEXT")
    private String skills;

    // Missing skills
    @Column(columnDefinition = "TEXT")
    private String missingSkills;

    // Improvement suggestions
    @Column(columnDefinition = "LONGTEXT")
    private String suggestions;
}