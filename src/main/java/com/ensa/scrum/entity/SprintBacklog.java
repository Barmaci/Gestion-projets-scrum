package com.ensa.scrum.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "sprint_backlog")
@Getter
@Setter
public class SprintBacklog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @OneToMany(mappedBy = "sprintBacklog", fetch = FetchType.LAZY)
    private List<UserStory> userStories;

}
