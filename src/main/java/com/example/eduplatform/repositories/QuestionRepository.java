package com.example.eduplatform.repositories;

import com.example.eduplatform.entities.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}

