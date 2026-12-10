package com.ensa.scrum.service;

import com.ensa.scrum.dto.task.CreateTaskDto;
import com.ensa.scrum.dto.task.ResponseTaskDto;
import com.ensa.scrum.entity.Task;
import com.ensa.scrum.entity.UserStory;
import com.ensa.scrum.mapper.TaskMapper;
import com.ensa.scrum.repository.TaskRepository;
import com.ensa.scrum.repository.UserStoryRepository;
import com.ensa.scrum.service.contract.ITaskService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskService implements ITaskService {
    private final TaskRepository taskRepository;
    private final UserStoryRepository userStoryRepository;
    private final TaskMapper mapper;


    @Override
    @Transactional
    public ResponseTaskDto create(Long userStoryId, CreateTaskDto dto) {
        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new IllegalArgumentException("User story not found"));

        Optional.ofNullable(userStory.getSprintBacklog())
                .orElseThrow(() -> new IllegalStateException(
                        "A task can only be created for a user story assigned to a sprint backlog"));

        Task task = new Task();
        task.setTitre(dto.titre());
        task.setDescription(dto.description());
        task.setUserStory(userStory);

        return mapper.toResponseTaskDto(taskRepository.save(task));
    }
}
