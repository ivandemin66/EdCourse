package com.example.eduplatform.repositories;

import com.example.eduplatform.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}

