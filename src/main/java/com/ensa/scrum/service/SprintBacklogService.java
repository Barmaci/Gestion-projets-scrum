package com.ensa.scrum.service;

import com.ensa.scrum.dto.sprint.CreateSprintDto;
import com.ensa.scrum.dto.sprint.ResponseSprintDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;
import com.ensa.scrum.entity.Project;
import com.ensa.scrum.entity.SprintBacklog;
import com.ensa.scrum.entity.UserStory;
import com.ensa.scrum.repository.SprintBacklogRepository;
import com.ensa.scrum.repository.TaskRepository;
import com.ensa.scrum.repository.ProjectRepository;
import com.ensa.scrum.mapper.SprintBacklogMapper;
import com.ensa.scrum.mapper.UserStoryMapper;
import com.ensa.scrum.repository.UserStoryRepository;
import com.ensa.scrum.service.contract.ISprintBacklogService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
// Business service for Sprint CRUD and User Story assignment.

@Service
@RequiredArgsConstructor
public class SprintBacklogService implements ISprintBacklogService {
    private final SprintBacklogRepository sprintBacklogRepository;
    private final UserStoryRepository userStoryRepository;
    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final SprintBacklogMapper mapper;
    private final UserStoryMapper userStoryMapper;


    // Creates a new resource.
    @Override
    @Transactional
    public ResponseSprintDto create(Long projectId, CreateSprintDto dto) {
        Optional.of(dto.endDate())
                .filter(endDate -> !endDate.isBefore(dto.startDate()))
                .orElseThrow(() -> new IllegalArgumentException(
                        "Sprint end date must be on or after start date"));
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Project not found"));
        SprintBacklog sprint = SprintBacklog.builder()
                .name(dto.name())
                .goal(dto.goal())
                .startDate(dto.startDate())
                .endDate(dto.endDate())
                .status(dto.status())
                .project(project)
                .build();
        return mapper.toResponseSprintDto(sprintBacklogRepository.save(sprint));
    }

    // Returns all matching resources.
    @Override
    @Transactional(readOnly = true)
    public java.util.List<ResponseSprintDto> getAll(Long projectId) {
        Optional.of(projectId)
                .filter(projectRepository::existsById)
                .orElseThrow(() -> new IllegalArgumentException("Project not found"));
        return sprintBacklogRepository.findByProjectId(projectId).stream()
                .map(mapper::toResponseSprintDto)
                .toList();
    }

    // Returns one resource for the given identifiers.
    @Override
    @Transactional(readOnly = true)
    public ResponseSprintDto get(Long projectId, Long sprintBacklogId) {
        SprintBacklog sprint = requireSprintInProject(projectId, sprintBacklogId);
        return mapper.toResponseSprintDto(sprint);
    }

    @Override
    @Transactional(readOnly = true)
    public java.util.List<ResponseUserStoryDto> getUserStories(
            Long projectId, Long sprintBacklogId) {
        requireSprintInProject(projectId, sprintBacklogId);
        return userStoryRepository
                .findBySprintBacklog_IdAndSprintBacklog_Project_Id(sprintBacklogId, projectId)
                .stream()
                .map(userStoryMapper::toResponseUserStoryDto)
                .toList();
    }

    // Updates an existing resource.
    @Override
    @Transactional
    public ResponseSprintDto update(Long projectId, Long sprintBacklogId, CreateSprintDto dto) {
        Optional.of(dto.endDate())
                .filter(endDate -> !endDate.isBefore(dto.startDate()))
                .orElseThrow(() -> new IllegalArgumentException(
                        "Sprint end date must be on or after start date"));
        SprintBacklog sprint = requireSprintInProject(projectId, sprintBacklogId);
        sprint.setName(dto.name());
        sprint.setGoal(dto.goal());
        sprint.setStartDate(dto.startDate());
        sprint.setEndDate(dto.endDate());
        Optional.ofNullable(dto.status()).ifPresent(sprint::setStatus);
        return mapper.toResponseSprintDto(sprintBacklogRepository.save(sprint));
    }

    // Deletes an existing resource.
    @Override
    @Transactional
    public void delete(Long projectId, Long sprintBacklogId) {
        SprintBacklog sprint = requireSprintInProject(projectId, sprintBacklogId);
        userStoryRepository.findBySprintBacklogId(sprintBacklogId)
                .stream()
                .findAny()
                .ifPresent(story -> {
                    throw new IllegalStateException("A sprint with User Stories cannot be deleted");
                });
        sprintBacklogRepository.delete(sprint);
    }

    private SprintBacklog requireSprintInProject(Long projectId, Long sprintBacklogId) {
        SprintBacklog sprint = sprintBacklogRepository.findById(sprintBacklogId)
                .orElseThrow(() -> new IllegalArgumentException("Sprint backlog not found"));
        Optional.of(sprint)
                .filter(item -> projectId.equals(item.getProject().getId()))
                .orElseThrow(() -> new IllegalArgumentException(
                        "Sprint backlog not found in project " + projectId));
        return sprint;
    }

    // Assigns a User Story to a Sprint.
    @Override
    @Transactional
    public void assignUserStory(Long sprintBacklogId, Long userStoryId) {
        SprintBacklog sprint = sprintBacklogRepository.findById(sprintBacklogId)
                .orElseThrow(() -> new IllegalArgumentException("Sprint backlog not found"));

        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new IllegalArgumentException("User story not found"));

        Optional.of(userStory)
                .filter(story -> sprint.getProject().getId().equals(
                        story.getEpic().getProductBacklog().getProject().getId()))
                .orElseThrow(() -> new IllegalArgumentException(
                        "User Story and Sprint must belong to the same project"));

        userStory.setSprintBacklog(sprint);
        userStoryRepository.save(userStory);
    }

    // Removes a User Story from a Sprint.
    @Override
    @Transactional
    public void removeUserStory(Long sprintBacklogId, Long userStoryId) {
        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new IllegalArgumentException("User story not found"));

        Optional.ofNullable(userStory.getSprintBacklog())
                .filter(sprint -> sprintBacklogId.equals(sprint.getId()))
                .orElseThrow(() -> new IllegalArgumentException(
                        "User story is not assigned to this sprint backlog"));

        Optional.of(taskRepository.existsByUserStoryId(userStoryId))
                .filter(hasTasks -> !hasTasks)
                .orElseThrow(() -> new IllegalStateException(
                        "A user story with tasks cannot leave its sprint backlog"));

        userStoryRepository.unassignFromSprint(userStory.getId());
    }
}

