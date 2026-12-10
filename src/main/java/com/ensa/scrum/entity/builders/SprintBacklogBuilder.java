package com.ensa.scrum.entity.builders;

import com.ensa.scrum.entity.SprintBacklog;
import com.ensa.scrum.entity.UserStory;

import java.util.List;

public class SprintBacklogBuilder {
    private String name;
    private List<UserStory> userStories;

    public SprintBacklogBuilder name(String name) {
        this.name = name;
        return this;
    }

    public SprintBacklogBuilder userStories(List<UserStory> userStories) {
        this.userStories = userStories;
        return this;
    }

    public SprintBacklog build() {
        SprintBacklog sprintBacklog = new SprintBacklog();
        sprintBacklog.setName(name);
        sprintBacklog.setUserStories(userStories);
        return sprintBacklog;
    }
}
