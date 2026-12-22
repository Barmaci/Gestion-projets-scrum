package com.ensa.scrum.entity.builders;

import com.ensa.scrum.entity.*;


import java.util.List;

public class UserStoryBuilder {
    private String title;
    private String description;
    private Integer priority;
    private String acceptanceCriteria;
    private UserStoryStatus status;
    private Epic epic;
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

    public UserStoryBuilder acceptanceCriteria(String acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
        return this;
    }

    public UserStoryBuilder status(UserStoryStatus status) {// changé
        this.status = status;
        return this;
    }

    public UserStoryBuilder epic(Epic epic) {
        this.epic = epic;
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
        userStory.setAcceptanceCriteria(acceptanceCriteria);
        userStory.setStatus(status);
        userStory.setEpic(epic);
        userStory.setSprintBacklog(sprintBacklog);
        userStory.setTasks(tasks);
        return userStory;
    }
}
