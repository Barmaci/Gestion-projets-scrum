package com.ensa.scrum.entity.builders;

import com.ensa.scrum.entity.Epic;
import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.entity.SprintBacklog;
import com.ensa.scrum.entity.Task;
import com.ensa.scrum.entity.UserStory;

import java.util.List;
import java.util.Optional;

public class UserStoryBuilder {
    private String title;
    private String description;
    private Integer priority;
    private String status;
    private Epic epic;
    private ProductBacklog productBacklog;
    private SprintBacklog sprintBacklog;
    private List<Task> tasks;

    public UserStoryBuilder title(String title) {
        this.title = title;
        return this;
    }

    public UserStoryBuilder description(String description) {
        this.description = description;
        return this;
    }

    public UserStoryBuilder priority(Integer priority) {
        this.priority = priority;
        return this;
    }

    public UserStoryBuilder status(String status) {
        this.status = status;
        return this;
    }

    public UserStoryBuilder epic(Optional<Epic> epic) {
        epic.ifPresent(value -> this.epic = value); // IF an epic is provided we then inject it
        return this;
    }

    public UserStoryBuilder productBacklog(ProductBacklog productBacklog) {
        this.productBacklog = productBacklog;
        return this;
    }

    public UserStoryBuilder sprintBacklog(SprintBacklog sprintBacklog) {
        this.sprintBacklog = sprintBacklog;
        return this;
    }

    public UserStoryBuilder tasks(List<Task> tasks) {
        this.tasks = tasks;
        return this;
    }

    public UserStory build() {
        UserStory userStory = new UserStory();
        userStory.setTitle(title);
        userStory.setDescription(description);
        userStory.setPriority(priority);
        userStory.setStatus(status);
        userStory.setEpic(epic);
        userStory.setProductBacklog(productBacklog);
        userStory.setSprintBacklog(sprintBacklog);
        userStory.setTasks(tasks);
        return userStory;
    }
}
