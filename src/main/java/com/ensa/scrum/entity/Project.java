package com.ensa.scrum.entity;

import com.ensa.scrum.entity.builders.ProjectBuilder;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "project")
@Getter
@Setter
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "project", fetch = FetchType.LAZY)
    private List<ProductBacklog> productBacklogs;

    public static ProjectBuilder builder() {
        return new ProjectBuilder();
    }
}
