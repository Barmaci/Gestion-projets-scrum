package com.ensa.scrum.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    private  String titre;

    private String description;

    @ManyToOne
    @JoinColumn(name = "user_story_id")
    private UserStory userStory;
}
