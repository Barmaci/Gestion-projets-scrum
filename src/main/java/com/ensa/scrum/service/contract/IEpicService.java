package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.epic.CreateEpicDto;
import com.ensa.scrum.dto.epic.ResponseEpicDto;

import java.util.List;

// Service contract for Epic operations.
public interface IEpicService {
    ResponseEpicDto createEpic(Long backlogId, CreateEpicDto dto);

    List<ResponseEpicDto> getAll(Long backlogId);

    ResponseEpicDto get(Long backlogId, Long epicId);

    ResponseEpicDto update(Long backlogId, Long epicId, CreateEpicDto dto);

    void delete(Long backlogId, Long epicId);
}
