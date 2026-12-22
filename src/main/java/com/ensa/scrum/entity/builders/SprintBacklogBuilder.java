package com.ensa.scrum.entity.builders;

import com.ensa.scrum.entity.Project;
import com.ensa.scrum.entity.SprintBacklog;
import com.ensa.scrum.entity.SprintStatus;
import com.ensa.scrum.entity.UserStory;

import java.time.LocalDate;
import java.util.List;

public class SprintBacklogBuilder {
    private String name;
    private String goal;
    private LocalDate startDate;
    private LocalDate endDate;
    private SprintStatus status;
    private Project project;
    private List<UserStory> userStories;

    public SprintBacklogBuilder name(String name) {
        this.name = name;
        return this;
    }

    public SprintBacklogBuilder goal(String goal) {
        this.goal = goal;
        return this;
    }

    public SprintBacklogBuilder startDate(LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public SprintBacklogBuilder endDate(LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public SprintBacklogBuilder status(SprintStatus status) {
        this.status = status;
        return this;
    }

    public SprintBacklogBuilder project(Project project) {
        this.project = project;
        return this;
    }

    public SprintBacklogBuilder userStories(List<UserStory> userStories) {
        this.userStories = userStories;
        return this;
    }

    public SprintBacklog build() {
        SprintBacklog sprintBacklog = new SprintBacklog();
        sprintBacklog.setName(name);
        sprintBacklog.setGoal(goal);
        sprintBacklog.setStartDate(startDate);
        sprintBacklog.setEndDate(endDate);
        sprintBacklog.setStatus(status == null ? SprintStatus.PLANNED : status);
        sprintBacklog.setProject(project);
        sprintBacklog.setUserStories(userStories);
        return sprintBacklog;
    }
}
