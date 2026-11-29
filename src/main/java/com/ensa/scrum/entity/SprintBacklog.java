package com.ensa.scrum.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "sprint_backlog")
public class SprintBacklog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

}
