package com.ensa.scrum.entity;

import jakarta.persistence.*;

import java.util.List;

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

    @ManyToOne
    @JoinColumn(name = "epic_id")
    private Epic epic;

    @OneToMany(mappedBy = "userStory", fetch = FetchType.LAZY)
    private List<Task> tasks;


}
