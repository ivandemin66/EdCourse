package com.example.eduplatform.services;

import com.example.eduplatform.entities.AnswerOption;
import com.example.eduplatform.entities.Question;
import com.example.eduplatform.entities.Quiz;
import com.example.eduplatform.entities.QuizSubmission;
import com.example.eduplatform.entities.User;
import com.example.eduplatform.repositories.AnswerOptionRepository;
import com.example.eduplatform.repositories.QuestionRepository;
import com.example.eduplatform.repositories.QuizRepository;
import com.example.eduplatform.repositories.QuizSubmissionRepository;
import com.example.eduplatform.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@Transactional
public class QuizService {
    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final AnswerOptionRepository answerOptionRepository;
    private final QuizSubmissionRepository quizSubmissionRepository;
    private final UserRepository userRepository;

    public QuizService(QuizRepository quizRepository, QuestionRepository questionRepository,
                       AnswerOptionRepository answerOptionRepository, QuizSubmissionRepository quizSubmissionRepository,
                       UserRepository userRepository) {
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.answerOptionRepository = answerOptionRepository;
        this.quizSubmissionRepository = quizSubmissionRepository;
        this.userRepository = userRepository;
    }

    public Quiz createQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    /**
     * answers: map questionId -> selectedAnswerOptionId (single choice)
     */
    public QuizSubmission takeQuiz(Long quizId, Long studentId, Map<Long, Long> answers) {
        Quiz quiz = quizRepository.findById(quizId).orElseThrow(() -> new IllegalArgumentException("Quiz not found"));
        User student = userRepository.findById(studentId).orElseThrow(() -> new IllegalArgumentException("Student not found"));

        int total = 0;
        int correct = 0;
        for (Question q : quiz.getQuestions()) {
            total++;
            Long selectedOptionId = answers.get(q.getId());
            if (selectedOptionId == null) continue;
            AnswerOption opt = answerOptionRepository.findById(selectedOptionId).orElse(null);
            if (opt != null && opt.isCorrect()) correct++;
        }
        double score = total == 0 ? 0.0 : (100.0 * correct) / total;
        QuizSubmission qs = new QuizSubmission();
        qs.setQuiz(quiz);
        qs.setStudent(student);
        qs.setScore(score);
        qs.setTakenAt(LocalDateTime.now());
        return quizSubmissionRepository.save(qs);
    }
}

