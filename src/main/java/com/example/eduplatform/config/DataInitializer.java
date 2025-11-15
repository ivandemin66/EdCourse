package com.example.eduplatform.config;

import com.example.eduplatform.entities.*;
import com.example.eduplatform.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final CourseRepository courseRepository;
    private final ModuleRepository moduleRepository;
    private final LessonRepository lessonRepository;
    private final AssignmentRepository assignmentRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final AnswerOptionRepository answerOptionRepository;

    public DataInitializer(UserRepository userRepository, CategoryRepository categoryRepository,
                           CourseRepository courseRepository, ModuleRepository moduleRepository,
                           LessonRepository lessonRepository, AssignmentRepository assignmentRepository,
                           EnrollmentRepository enrollmentRepository, QuizRepository quizRepository,
                           QuestionRepository questionRepository, AnswerOptionRepository answerOptionRepository) {
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.courseRepository = courseRepository;
        this.moduleRepository = moduleRepository;
        this.lessonRepository = lessonRepository;
        this.assignmentRepository = assignmentRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.answerOptionRepository = answerOptionRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (userRepository.count() > 0) return; // already initialized

        User teacher = new User();
        teacher.setName("Ivan Teacher");
        teacher.setEmail("teacher@example.com");
        teacher.setRole(UserRole.TEACHER);
        userRepository.save(teacher);

        User student = new User();
        student.setName("Olga Student");
        student.setEmail("student@example.com");
        student.setRole(UserRole.STUDENT);
        userRepository.save(student);

        Category cat = new Category();
        cat.setName("Programming");
        categoryRepository.save(cat);

        Course course = new Course();
        course.setTitle("Intro to Hibernate");
        course.setDescription("Basics of JPA and Hibernate");
        course.setCategory(cat);
        course.setTeacher(teacher);
        courseRepository.save(course);

        com.example.eduplatform.entities.Module m1 = new com.example.eduplatform.entities.Module();
        m1.setTitle("Module 1");
        m1.setCourse(course);
        moduleRepository.save(m1);

        com.example.eduplatform.entities.Lesson lesson = new com.example.eduplatform.entities.Lesson();
        lesson.setTitle("Lesson 1");
        lesson.setContent("Content of lesson 1");
        lesson.setModule(m1);
        lessonRepository.save(lesson);

        com.example.eduplatform.entities.Assignment asg = new com.example.eduplatform.entities.Assignment();
        asg.setTitle("Homework 1");
        asg.setDescription("Do exercise 1");
        asg.setLesson(lesson);
        asg.setDueDate(LocalDateTime.now().plusDays(7));
        assignmentRepository.save(asg);

        Enrollment e = new Enrollment();
        e.setCourse(course);
        e.setStudent(student);
        e.setEnrollmentDate(java.time.LocalDate.now());
        e.setStatus("ACTIVE");
        enrollmentRepository.save(e);

        com.example.eduplatform.entities.Quiz quiz = new com.example.eduplatform.entities.Quiz();
        quiz.setTitle("Quiz 1");
        quiz.setModule(m1);
        quizRepository.save(quiz);

        com.example.eduplatform.entities.Question q = new com.example.eduplatform.entities.Question();
        q.setText("2+2=?");
        q.setQuiz(quiz);
        q.setType("SINGLE_CHOICE");
        questionRepository.save(q);

        com.example.eduplatform.entities.AnswerOption o1 = new com.example.eduplatform.entities.AnswerOption();
        o1.setText("3");
        o1.setCorrect(false);
        o1.setQuestion(q);
        answerOptionRepository.save(o1);

        com.example.eduplatform.entities.AnswerOption o2 = new com.example.eduplatform.entities.AnswerOption();
        o2.setText("4");
        o2.setCorrect(true);
        o2.setQuestion(q);
        answerOptionRepository.save(o2);

    }
}
