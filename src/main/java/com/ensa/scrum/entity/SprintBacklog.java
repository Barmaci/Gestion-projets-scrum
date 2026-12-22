package com.ensa.scrum.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.ensa.scrum.entity.builders.SprintBacklogBuilder;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "sprint_backlog")
@Getter
@Setter
public class SprintBacklog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String goal;

    private LocalDate startDate;

    private LocalDate endDate;

    @Enumerated(EnumType.STRING)
    private SprintStatus status = SprintStatus.PLANNED;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @OneToMany(mappedBy = "sprintBacklog", fetch = FetchType.LAZY)
    private List<UserStory> userStories;

    public static SprintBacklogBuilder builder() {
        return new SprintBacklogBuilder();
    }
}
