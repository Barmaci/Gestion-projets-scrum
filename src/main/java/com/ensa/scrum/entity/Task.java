package com.ensa.scrum.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.ensa.scrum.entity.builders.TaskBuilder;

@Entity
@Table(name = "tasks")
@Getter
@Setter
public class Task {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_story_id", nullable = false)
    private UserStory userStory;

    public static TaskBuilder builder() {
        return new TaskBuilder();
    }
}
