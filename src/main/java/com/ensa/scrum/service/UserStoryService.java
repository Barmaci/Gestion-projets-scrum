package com.ensa.scrum.service;

import com.ensa.scrum.dto.userstory.CreateUserStoryDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;
import com.ensa.scrum.entity.Epic;
import com.ensa.scrum.entity.UserStory;
import com.ensa.scrum.entity.UserStoryStatus;
import com.ensa.scrum.mapper.UserStoryMapper;
import com.ensa.scrum.repository.EpicRepository;
import com.ensa.scrum.repository.UserStoryRepository;
import com.ensa.scrum.service.contract.IUserStoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserStoryService implements IUserStoryService {
    private final UserStoryRepository userStoryRepository;
    private final UserStoryMapper mapper;
    private final EpicRepository epicRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ResponseUserStoryDto> findAllByEpic(Long productBacklogId, Long epicId) {
        Epic epic = requireEpicInBacklog(productBacklogId, epicId);
        return userStoryRepository.findByEpicId(epic.getId()).stream()
                .map(mapper::toResponseUserStoryDto)
                .toList();
    }

    @Override
    @Transactional
    public ResponseUserStoryDto create(Long productBacklogId, Long epicId, CreateUserStoryDto dto) {
        Epic epic = requireEpicInBacklog(productBacklogId, epicId);

        UserStory userStory = UserStory.builder()
                .title(dto.title())
                .description(dto.description())
                .priority(dto.priority())
                .status(UserStoryStatus.TO_DO)
                .epic(epic)
                .build();

        return mapper.toResponseUserStoryDto(userStoryRepository.save(userStory));
    }
    private Epic requireEpicInBacklog(Long productBacklogId, Long epicId) {
        return epicRepository.findByIdAndProductBacklogId(epicId, productBacklogId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Epic not found in product backlog " + productBacklogId));
    }
    private ResponseUserStoryDto changeStatus(Long userStoryId, UserStoryStatus newStatus) {//changé
        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new IllegalArgumentException("User story not found"));

        userStory.setStatus(newStatus);

        return mapper.toResponseUserStoryDto(userStoryRepository.save(userStory));
    }

    @Override
    @Transactional
    public ResponseUserStoryDto startProgress(Long userStoryId) {
        return changeStatus(userStoryId, UserStoryStatus.IN_PROGRESS);
    }

    @Override
    @Transactional
    public ResponseUserStoryDto block(Long userStoryId) {
        return changeStatus(userStoryId, UserStoryStatus.BLOCKED);
    }

    @Override
    @Transactional
    public ResponseUserStoryDto sendToTest(Long userStoryId) {
        return changeStatus(userStoryId, UserStoryStatus.IN_TEST);
    }

    @Override
    @Transactional
    public ResponseUserStoryDto markTested(Long userStoryId) {
        return changeStatus(userStoryId, UserStoryStatus.TESTED);
    }

    @Override
    @Transactional
    public ResponseUserStoryDto complete(Long userStoryId) {
        return changeStatus(userStoryId, UserStoryStatus.DONE);
    }
}
