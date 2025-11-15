package com.example.eduplatform.web;

import com.example.eduplatform.entities.Assignment;
import com.example.eduplatform.services.SubmissionService;
import com.example.eduplatform.repositories.AssignmentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {
    private final AssignmentRepository assignmentRepository;
    private final SubmissionService submissionService;

    public AssignmentController(AssignmentRepository assignmentRepository, SubmissionService submissionService) {
        this.assignmentRepository = assignmentRepository;
        this.submissionService = submissionService;
    }

    @PostMapping
    public ResponseEntity<Assignment> create(@Valid @RequestBody Assignment assignment) {
        Assignment saved = assignmentRepository.save(assignment);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Assignment> get(@PathVariable Long id) {
        return assignmentRepository.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/submit")
    public ResponseEntity<?> submit(@PathVariable Long id, @RequestParam Long studentId, @RequestBody String content) {
        return ResponseEntity.ok(submissionService.submit(id, studentId, content));
    }
}

