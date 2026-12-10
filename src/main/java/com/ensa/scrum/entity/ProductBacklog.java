package com.ensa.scrum.entity;

import com.ensa.scrum.entity.builders.ProductBacklogBuilder;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "product_backlog")
@Getter
@Setter
public class ProductBacklog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id")
    private Project project;

    @OneToMany(mappedBy = "productBacklog", fetch = FetchType.LAZY)
    private List<Epic> epics;

    @OneToMany(mappedBy = "productBacklog", fetch = FetchType.LAZY)
    private List<UserStory> userStories;


    // Builder
    public static ProductBacklogBuilder builder(){
        return new ProductBacklogBuilder();
    }
}
