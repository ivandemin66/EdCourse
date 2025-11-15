package com.example.eduplatform.services;

import com.example.eduplatform.entities.Assignment;
import com.example.eduplatform.entities.Submission;
import com.example.eduplatform.entities.User;
import com.example.eduplatform.repositories.AssignmentRepository;
import com.example.eduplatform.repositories.SubmissionRepository;
import com.example.eduplatform.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class SubmissionService {
    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    public SubmissionService(SubmissionRepository submissionRepository, AssignmentRepository assignmentRepository, UserRepository userRepository) {
        this.submissionRepository = submissionRepository;
        this.assignmentRepository = assignmentRepository;
        this.userRepository = userRepository;
    }

    public Submission submit(Long assignmentId, Long studentId, String content) {
        if (submissionRepository.existsByAssignmentIdAndStudentId(assignmentId, studentId)) {
            throw new IllegalStateException("Submission already exists");
        }
        Assignment assignment = assignmentRepository.findById(assignmentId).orElseThrow(() -> new IllegalArgumentException("Assignment not found"));
        User student = userRepository.findById(studentId).orElseThrow(() -> new IllegalArgumentException("Student not found"));
        Submission s = new Submission();
        s.setAssignment(assignment);
        s.setStudent(student);
        s.setContent(content);
        s.setSubmittedAt(LocalDateTime.now());
        return submissionRepository.save(s);
    }

    public Submission gradeSubmission(Long submissionId, Integer score, String feedback) {
        Submission s = submissionRepository.findById(submissionId).orElseThrow(() -> new IllegalArgumentException("Submission not found"));
        s.setScore(score);
        s.setFeedback(feedback);
        return submissionRepository.save(s);
    }
}
