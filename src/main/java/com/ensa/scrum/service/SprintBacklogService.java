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

        if (userStory.getSprintBacklog() == null
                || !sprintBacklogId.equals(userStory.getSprintBacklog().getId())) {
            throw new IllegalArgumentException("User story is not assigned to this sprint backlog");
        }

        if (taskRepository.existsByUserStoryId(userStoryId)) {
            throw new IllegalStateException(
                    "A user story with tasks cannot leave its sprint backlog");
        }

        userStoryRepository.unassignFromSprint(userStory.getId());
    }
}

