package com.ensa.scrum.entity;

import com.ensa.scrum.entity.builders.ProjectBuilder;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "project")
@Getter
@Setter
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToOne(mappedBy = "project")
    private ProductBacklog productBacklog;


    // Builder
    public static ProjectBuilder builder(){
        return  new ProjectBuilder();
    }
}
