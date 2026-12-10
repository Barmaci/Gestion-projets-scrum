package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.userstory.CreateUserStoryDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;

public interface IUserStoryService {
    ResponseUserStoryDto create(Long productBacklogId, CreateUserStoryDto dto);
}
