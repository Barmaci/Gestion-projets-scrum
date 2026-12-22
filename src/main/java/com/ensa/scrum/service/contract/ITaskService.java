package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.task.CreateTaskDto;
import com.ensa.scrum.dto.task.ResponseTaskDto;
import com.ensa.scrum.entity.TaskStatus;

import java.util.List;

// Service contract for Task operations.
public interface ITaskService {
    ResponseTaskDto create(Long userStoryId, CreateTaskDto dto);
    List<ResponseTaskDto> getAll(Long userStoryId);

    ResponseTaskDto get(Long userStoryId, Long taskId);

    ResponseTaskDto update(Long userStoryId, Long taskId, CreateTaskDto dto);

    ResponseTaskDto changeStatus(Long userStoryId, Long taskId, TaskStatus status);

    void delete(Long userStoryId, Long taskId);
}
