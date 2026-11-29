package com.ensa.scrum.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "epic")
public class Epic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    private String description;

    @ManyToOne
    private ProductBacklog productBacklog;
}
