package com.example.eduplatform.web;

import com.example.eduplatform.entities.Quiz;
import com.example.eduplatform.entities.QuizSubmission;
import com.example.eduplatform.services.QuizService;
import com.example.eduplatform.repositories.QuizRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {
    private final QuizService quizService;
    private final QuizRepository quizRepository;

    public QuizController(QuizService quizService, QuizRepository quizRepository) {
        this.quizService = quizService;
        this.quizRepository = quizRepository;
    }

    @PostMapping
    public ResponseEntity<Quiz> create(@RequestBody Quiz quiz) {
        return ResponseEntity.ok(quizService.createQuiz(quiz));
    }

    @GetMapping
    public ResponseEntity<List<Quiz>> list() {
        return ResponseEntity.ok(quizRepository.findAll());
    }

    @PostMapping("/{id}/take")
    public ResponseEntity<QuizSubmission> take(@PathVariable Long id, @RequestParam Long studentId, @RequestBody Map<Long, Long> answers) {
        return ResponseEntity.ok(quizService.takeQuiz(id, studentId, answers));
    }
}

