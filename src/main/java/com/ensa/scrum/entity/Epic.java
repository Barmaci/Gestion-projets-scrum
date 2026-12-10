package com.ensa.scrum.entity;

import com.ensa.scrum.entity.builders.EpicBuilder;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "epic")
@Getter
@Setter
public class Epic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_backlog_id", nullable = false)
    private ProductBacklog productBacklog;

    @OneToMany(mappedBy = "epic", fetch = FetchType.LAZY)
    private List<UserStory> userStories;


    // Builder
    public static EpicBuilder builder(){
        return new EpicBuilder();
    }
}
