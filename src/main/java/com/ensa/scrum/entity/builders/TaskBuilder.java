package com.ensa.scrum.entity.builders;

import com.ensa.scrum.entity.Task;
import com.ensa.scrum.entity.UserStory;

public class TaskBuilder {
    private String title;
    private String description;
    private UserStory userStory;

    public TaskBuilder title(String title) {
        this.title = title;
        return this;
    }

    public TaskBuilder description(String description) {
        this.description = description;
        return this;
    }

    public TaskBuilder userStory(UserStory userStory) {
        this.userStory = userStory;
        return this;
    }

    public Task build() {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setUserStory(userStory);
        return task;
    }
}
