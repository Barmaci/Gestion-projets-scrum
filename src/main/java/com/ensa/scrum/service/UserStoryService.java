package com.ensa.scrum.service;

import com.ensa.scrum.dto.userstory.CreateUserStoryDto;
import com.ensa.scrum.audit.Audited;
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
import java.util.Optional;
// Business service for User Story CRUD and status transitions.

@Service
@RequiredArgsConstructor
public class UserStoryService implements IUserStoryService {
    private final UserStoryRepository userStoryRepository;
    private final UserStoryMapper mapper;
    private final EpicRepository epicRepository;

    // Returns matching resources.
    @Override
    @Transactional(readOnly = true)
    public List<ResponseUserStoryDto> findAllByEpic(Long productBacklogId, Long epicId) {
        Epic epic = requireEpicInBacklog(productBacklogId, epicId);
        return userStoryRepository.findByEpicId(epic.getId()).stream()
                .map(mapper::toResponseUserStoryDto)
                .toList();
    }

    // Creates a new resource.
    @Override
    @Transactional
    public ResponseUserStoryDto create(Long productBacklogId, Long epicId, CreateUserStoryDto dto) {
        Epic epic = requireEpicInBacklog(productBacklogId, epicId);

        UserStory userStory = UserStory.builder()
                .title(dto.title())
                .description(dto.description())
                .priority(dto.priority())
                .acceptanceCriteria(Optional.ofNullable(dto.acceptanceCriteria()).orElse(""))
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
    private ResponseUserStoryDto changeStatus(Long userStoryId, UserStoryStatus newStatus) {
        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new IllegalArgumentException("User story not found"));

        validateStatusTransition(userStory.getStatus(), newStatus, userStory);
        userStory.setStatus(newStatus);

        return mapper.toResponseUserStoryDto(userStoryRepository.save(userStory));
    }

    private void validateStatusTransition(UserStoryStatus current, UserStoryStatus next, UserStory userStory) {
        Optional.of(next)
                .filter(current::canTransitionTo)
                .orElseThrow(() -> new IllegalStateException(
                        "Invalid User Story status transition: " + current + " -> " + next));

        Optional.of(next)
                .filter(UserStoryStatus.DONE::equals)
                .ifPresent(doneStatus -> Optional.ofNullable(userStory.getAcceptanceCriteria())
                        .filter(criteria -> !criteria.isBlank())
                        .orElseThrow(() -> new IllegalStateException(
                                "Acceptance criteria are required before completing a User Story")));
    }

    // Moves a User Story to in-progress status.
    @Override
    @Transactional
    @Audited(action = "USER_STORY_STATUS_CHANGE", resourceIdArgIndex = 0)
    public ResponseUserStoryDto startProgress(Long userStoryId) {
        return changeStatus(userStoryId, UserStoryStatus.IN_PROGRESS);
    }

    // Moves a User Story to blocked status.
    @Override
    @Transactional
    @Audited(action = "USER_STORY_STATUS_CHANGE", resourceIdArgIndex = 0)
    public ResponseUserStoryDto block(Long userStoryId) {
        return changeStatus(userStoryId, UserStoryStatus.BLOCKED);
    }

    // Moves a User Story to in-test status.
    @Override
    @Transactional
    @Audited(action = "USER_STORY_STATUS_CHANGE", resourceIdArgIndex = 0)
    public ResponseUserStoryDto sendToTest(Long userStoryId) {
        return changeStatus(userStoryId, UserStoryStatus.IN_TEST);
    }

    // Moves a User Story to tested status.
    @Override
    @Transactional
    @Audited(action = "USER_STORY_STATUS_CHANGE", resourceIdArgIndex = 0)
    public ResponseUserStoryDto markTested(Long userStoryId) {
        return changeStatus(userStoryId, UserStoryStatus.TESTED);
    }

    // Moves a User Story to done status.
    @Override
    @Transactional
    @Audited(action = "USER_STORY_STATUS_CHANGE", resourceIdArgIndex = 0)
    public ResponseUserStoryDto complete(Long userStoryId) {
        return changeStatus(userStoryId, UserStoryStatus.DONE);
    }

    // Returns one resource for the given identifiers.
    @Override
    @Transactional(readOnly = true)
    public ResponseUserStoryDto get(Long productBacklogId, Long epicId, Long userStoryId) {
        UserStory userStory = requireUserStoryInEpic(productBacklogId, epicId, userStoryId);
        return mapper.toResponseUserStoryDto(userStory);
    }

    // Updates an existing resource.
    @Override
    @Transactional
    public ResponseUserStoryDto update(Long productBacklogId, Long epicId, Long userStoryId, CreateUserStoryDto dto) {
        UserStory userStory = requireUserStoryInEpic(productBacklogId, epicId, userStoryId);
        userStory.setTitle(dto.title());
        userStory.setDescription(dto.description());
        userStory.setPriority(dto.priority());
        userStory.setAcceptanceCriteria(Optional.ofNullable(dto.acceptanceCriteria()).orElse(""));
        return mapper.toResponseUserStoryDto(userStoryRepository.save(userStory));
    }

    // Deletes an existing resource.
    @Override
    @Transactional
    public void delete(Long productBacklogId, Long epicId, Long userStoryId) {
        UserStory userStory = requireUserStoryInEpic(productBacklogId, epicId, userStoryId);
        Optional.ofNullable(userStory.getTasks())
                .orElse(List.of())
                .stream()
                .findAny()
                .ifPresent(task -> {
                    throw new IllegalStateException("A User Story with tasks cannot be deleted");
                });
        userStoryRepository.delete(userStory);
    }

    // Moves a User Story to another Epic.
    @Override
    @Transactional
    public ResponseUserStoryDto moveToEpic(Long productBacklogId, Long userStoryId, Long targetEpicId) {
        Epic targetEpic = requireEpicInBacklog(productBacklogId, targetEpicId);
        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new IllegalArgumentException("User story not found"));

        Optional.ofNullable(userStory.getEpic())
                .filter(epic -> productBacklogId.equals(epic.getProductBacklog().getId()))
                .orElseThrow(() -> new IllegalArgumentException(
                        "User Story is not in product backlog " + productBacklogId));

        userStory.setEpic(targetEpic);
        return mapper.toResponseUserStoryDto(userStoryRepository.save(userStory));
    }

    private UserStory requireUserStoryInEpic(Long productBacklogId, Long epicId, Long userStoryId) {
        Epic epic = requireEpicInBacklog(productBacklogId, epicId);
        return userStoryRepository.findById(userStoryId)
                .filter(story -> story.getEpic().getId().equals(epic.getId()))
                .orElseThrow(() -> new IllegalArgumentException("User Story not found in Epic " + epicId));
    }
}
