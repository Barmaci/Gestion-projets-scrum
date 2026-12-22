package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.userstory.CreateUserStoryDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;

import java.util.List;

// Service contract for User Story operations.
public interface IUserStoryService {
    List<ResponseUserStoryDto> findAllByEpic(Long productBacklogId, Long epicId);
    ResponseUserStoryDto create(Long productBacklogId, Long epicId, CreateUserStoryDto dto);
    ResponseUserStoryDto startProgress(Long userStoryId);
    ResponseUserStoryDto block(Long userStoryId);
    ResponseUserStoryDto sendToTest(Long userStoryId);
    ResponseUserStoryDto markTested(Long userStoryId);
    ResponseUserStoryDto complete(Long userStoryId);

    ResponseUserStoryDto get(Long productBacklogId, Long epicId, Long userStoryId);

    ResponseUserStoryDto update(Long productBacklogId, Long epicId, Long userStoryId, CreateUserStoryDto dto);

    void delete(Long productBacklogId, Long epicId, Long userStoryId);

    ResponseUserStoryDto moveToEpic(Long productBacklogId, Long userStoryId, Long targetEpicId);
}
