package com.ensa.scrum.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.ensa.scrum.entity.builders.UserStoryBuilder;

import java.util.List;

@Entity
@Table(name = "user_story")
@Getter
@Setter
public class UserStory {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private Integer priority; // ??

    private String status; // ??

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "epic_id")
    private Epic epic;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_backlog_id", nullable = false)
    private ProductBacklog productBacklog;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sprint_backlog_id")
    private SprintBacklog sprintBacklog;

    @OneToMany(mappedBy = "userStory", fetch = FetchType.LAZY)
    private List<Task> tasks;

    public static UserStoryBuilder builder() {
        return new UserStoryBuilder();
    }
}
