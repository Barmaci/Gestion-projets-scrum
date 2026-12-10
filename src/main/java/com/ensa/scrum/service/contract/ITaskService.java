package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.task.CreateTaskDto;
import com.ensa.scrum.dto.task.ResponseTaskDto;

public interface ITaskService {
    ResponseTaskDto create(Long userStoryId, CreateTaskDto dto);
}
