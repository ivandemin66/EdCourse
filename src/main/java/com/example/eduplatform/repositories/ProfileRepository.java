package com.example.eduplatform.repositories;

import com.example.eduplatform.entities.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}

