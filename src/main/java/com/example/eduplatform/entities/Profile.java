package com.example.eduplatform.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "profiles")
@Getter
@Setter
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bio;

    private String avatarUrl;

    // Owning side of 1-1
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
