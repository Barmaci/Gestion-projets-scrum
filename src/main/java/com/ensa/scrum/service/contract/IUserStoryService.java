package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.userstory.CreateUserStoryDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;

import java.util.List;

public interface IUserStoryService {
    List<ResponseUserStoryDto> findAllByEpic(Long productBacklogId, Long epicId);

    ResponseUserStoryDto create(Long productBacklogId, Long epicId, CreateUserStoryDto dto);
}
