package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.task.CreateTaskDto;
import com.ensa.scrum.dto.task.ResponseTaskDto;

import java.util.List;

public interface ITaskService {
    ResponseTaskDto create(Long userStoryId, CreateTaskDto dto);
    List<ResponseTaskDto> getAll(Long userStoryId);
}
