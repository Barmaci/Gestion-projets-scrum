package com.ensa.scrum.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_story")
public class UserStory {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    private String description;

    private Integer priorite;

    private String statut;
}
