package com.example.eduplatform.repositories;

import com.example.eduplatform.entities.Module;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModuleRepository extends JpaRepository<Module, Long> {
}

