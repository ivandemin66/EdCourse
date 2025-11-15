package com.example.eduplatform.repositories;

import com.example.eduplatform.entities.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
}

