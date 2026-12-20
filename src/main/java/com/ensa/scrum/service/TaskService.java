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

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService implements ITaskService {
    private final TaskRepository taskRepository;
    private final UserStoryRepository userStoryRepository;
    private final TaskMapper mapper;

    public List<ResponseTaskDto> getAll(Long userStoryId) {
        List<Task> tasks = taskRepository.findByUserStoryId(userStoryId);

        return tasks.stream().map(mapper::toResponseTaskDto).toList();
    }

    @Override
    @Transactional
    public ResponseTaskDto create(Long userStoryId, CreateTaskDto dto) {
        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new IllegalArgumentException("User story not found"));


        Task task = Task.builder()
                .title(dto.title())
                .description(dto.description())
                .userStory(userStory)
                .build();

        return mapper.toResponseTaskDto(taskRepository.save(task));
    }
}
