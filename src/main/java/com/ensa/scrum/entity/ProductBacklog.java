package com.ensa.scrum.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "product_backlog")
public class ProductBacklog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @OneToOne
    @JoinColumn(name = "project_id")
    private Project project;

    @OneToMany(mappedBy = "productBacklog", fetch = FetchType.LAZY)
    private List<Epic> epics;
}
