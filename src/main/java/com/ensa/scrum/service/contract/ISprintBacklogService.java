package com.ensa.scrum.service.contract;

public interface ISprintBacklogService {
    void assignUserStory(Long sprintBacklogId, Long userStoryId);
    void removeUserStory(Long sprintBacklogId, Long userStoryId);
}
