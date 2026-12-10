package com.ensa.scrum.service;

import com.ensa.scrum.entity.SprintBacklog;
import com.ensa.scrum.entity.UserStory;
import com.ensa.scrum.repository.SprintBacklogRepository;
import com.ensa.scrum.repository.TaskRepository;
import com.ensa.scrum.repository.UserStoryRepository;
import com.ensa.scrum.service.contract.ISprintBacklogService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SprintBacklogService implements ISprintBacklogService {
    private final SprintBacklogRepository sprintBacklogRepository;
    private final UserStoryRepository userStoryRepository;
    private final TaskRepository taskRepository;


    @Override
    @Transactional
    public void assignUserStory(Long sprintBacklogId, Long userStoryId) {
        SprintBacklog sprint = sprintBacklogRepository.findById(sprintBacklogId)
                .orElseThrow(() -> new IllegalArgumentException("Sprint backlog not found"));

        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new IllegalArgumentException("User story not found"));

        userStory.setSprintBacklog(sprint);
        userStoryRepository.save(userStory);
    }

    @Override
    @Transactional
    public void removeUserStory(Long sprintBacklogId, Long userStoryId) {
        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new IllegalArgumentException("User story not found"));

        Optional.of(taskRepository.existsByUserStoryId(userStoryId))
                .filter(Boolean.FALSE::equals)
                .orElseThrow(() -> new IllegalStateException(
                        "A user story with tasks cannot leave its sprint backlog"));

        Optional.ofNullable(userStory.getSprintBacklog())
                .filter(sprint -> sprint.getId().equals(sprintBacklogId))
                .ifPresent(sprint -> userStoryRepository.unassignFromSprint(userStoryId));
    }
}
