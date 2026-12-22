package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.sprint.CreateSprintDto;
import com.ensa.scrum.dto.sprint.ResponseSprintDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;

import java.util.List;

// Service contract for Sprint operations.
public interface ISprintBacklogService {
    ResponseSprintDto create(Long projectId, CreateSprintDto dto);
    List<ResponseSprintDto> getAll(Long projectId);
    ResponseSprintDto get(Long projectId, Long sprintBacklogId);
    List<ResponseUserStoryDto> getUserStories(Long projectId, Long sprintBacklogId);
    ResponseSprintDto update(Long projectId, Long sprintBacklogId, CreateSprintDto dto);
    void delete(Long projectId, Long sprintBacklogId);
    void assignUserStory(Long sprintBacklogId, Long userStoryId);
    void removeUserStory(Long sprintBacklogId, Long userStoryId);
}
