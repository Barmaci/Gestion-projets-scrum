package com.ensa.scrum.service;

import com.ensa.scrum.dto.task.CreateTaskDto;
import com.ensa.scrum.dto.task.ResponseTaskDto;
import com.ensa.scrum.entity.Task;
import com.ensa.scrum.entity.UserStory;
import com.ensa.scrum.entity.TaskStatus;
import com.ensa.scrum.mapper.TaskMapper;
import com.ensa.scrum.repository.TaskRepository;
import com.ensa.scrum.repository.UserStoryRepository;
import com.ensa.scrum.repository.UserRepository;
import com.ensa.scrum.service.contract.ITaskService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
// Business service for Task CRUD, assignees, and status changes.

@Service
@RequiredArgsConstructor
public class TaskService implements ITaskService {
    private final TaskRepository taskRepository;
    private final UserStoryRepository userStoryRepository;
    private final TaskMapper mapper;
    private final UserRepository userRepository;

    // Returns all matching resources.
    public List<ResponseTaskDto> getAll(Long userStoryId) {
        List<Task> tasks = taskRepository.findByUserStoryId(userStoryId);

        return tasks.stream().map(mapper::toResponseTaskDto).toList();
    }

    // Creates a new resource.
    @Override
    @Transactional
    public ResponseTaskDto create(Long userStoryId, CreateTaskDto dto) {
        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new IllegalArgumentException("User story not found"));


        Task task = Task.builder()
                .title(dto.title())
                .description(dto.description())
                .status(Optional.ofNullable(dto.status()).orElse(TaskStatus.TO_DO))
                .userStory(userStory)
                .build();

        Optional.ofNullable(dto.assigneeId())
                .flatMap(userRepository::findById)
                .ifPresent(task::setAssignee);

        return mapper.toResponseTaskDto(taskRepository.save(task));
    }

    // Returns one resource for the given identifiers.
    @Override
    @Transactional(readOnly = true)
    public ResponseTaskDto get(Long userStoryId, Long taskId) {
        return mapper.toResponseTaskDto(requireTask(userStoryId, taskId));
    }

    // Updates an existing resource.
    @Override
    @Transactional
    public ResponseTaskDto update(Long userStoryId, Long taskId, CreateTaskDto dto) {
        Task task = requireTask(userStoryId, taskId);
        task.setTitle(dto.title());
        task.setDescription(dto.description());
        Optional.ofNullable(dto.status()).ifPresent(task::setStatus);
        Optional.ofNullable(dto.assigneeId())
                .flatMap(userRepository::findById)
                .ifPresent(task::setAssignee);
        return mapper.toResponseTaskDto(taskRepository.save(task));
    }

    // Changes the status of a resource.
    @Override
    @Transactional
    public ResponseTaskDto changeStatus(Long userStoryId, Long taskId, TaskStatus status) {
        Task task = requireTask(userStoryId, taskId);
        Optional.of(status)
                .filter(task.getStatus()::canTransitionTo)
                .orElseThrow(() -> new IllegalStateException("Invalid task status transition"));
        task.setStatus(status);
        return mapper.toResponseTaskDto(taskRepository.save(task));
    }

    // Deletes an existing resource.
    @Override
    @Transactional
    public void delete(Long userStoryId, Long taskId) {
        taskRepository.delete(requireTask(userStoryId, taskId));
    }

    private Task requireTask(Long userStoryId, Long taskId) {
        return taskRepository.findById(taskId)
                .filter(task -> task.getUserStory().getId().equals(userStoryId))
                .orElseThrow(() -> new IllegalArgumentException("Task not found for User Story " + userStoryId));
    }
}
