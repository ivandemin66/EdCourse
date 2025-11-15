package com.example.eduplatform.web;

import com.example.eduplatform.entities.Submission;
import com.example.eduplatform.services.SubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {
    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping
    public ResponseEntity<Submission> submit(@RequestParam Long assignmentId, @RequestParam Long studentId, @RequestBody String content) {
        Submission s = submissionService.submit(assignmentId, studentId, content);
        return ResponseEntity.ok(s);
    }

    @PostMapping("/{id}/grade")
    public ResponseEntity<Submission> grade(@PathVariable Long id, @RequestParam Integer score, @RequestBody(required = false) String feedback) {
        Submission graded = submissionService.gradeSubmission(id, score, feedback);
        return ResponseEntity.ok(graded);
    }
}
