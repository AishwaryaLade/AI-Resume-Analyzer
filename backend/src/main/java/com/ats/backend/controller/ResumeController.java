package com.ats.backend.controller;

import com.ats.backend.entity.Resume;
import com.ats.backend.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import com.ats.backend.dto.ResumeResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ResumeController {

    private final ResumeService resumeService;

    // ===========================
    // Upload Resume
    // ===========================
    @PostMapping(
        value = "/upload",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<ResumeResponse> uploadResume(
            @RequestParam("file") MultipartFile file) throws Exception {

        System.out.println("=================================");
        System.out.println("UPLOAD API HIT");
        System.out.println("File Name : " + file.getOriginalFilename());
        System.out.println("File Size : " + file.getSize());
        System.out.println("=================================");

        ResumeResponse result = resumeService.readResume(file);

        return ResponseEntity.ok(result);
    }

    // ===========================
    // Get All Resumes
    // ===========================
    @GetMapping("/all")
    public ResponseEntity<List<Resume>> getAllResumes() {
        return ResponseEntity.ok(resumeService.getAllResumes());
    }

    // ===========================
    // Get Resume By ID
    // ===========================
    @GetMapping("/{id}")
    public ResponseEntity<Resume> getResume(@PathVariable Long id) {
        return ResponseEntity.ok(resumeService.getResume(id));
    }

    // ===========================
    // Test API
    // ===========================
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("JWT Authentication Successful");
    }
}