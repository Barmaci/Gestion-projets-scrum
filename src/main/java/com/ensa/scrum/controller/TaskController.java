package com.ensa.scrum.controller;

import com.ensa.scrum.dto.task.CreateTaskDto;
import com.ensa.scrum.dto.task.ResponseTaskDto;
import com.ensa.scrum.service.contract.ITaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/user-stories/{userStoryId}/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final ITaskService taskService;

    @PostMapping
    public ResponseEntity<ResponseTaskDto> create(
            @PathVariable Long userStoryId,
            @Valid @RequestBody CreateTaskDto dto) {
        ResponseTaskDto created = taskService.create(userStoryId, dto);

        return ResponseEntity.created(
                URI.create("/user-stories/" + userStoryId + "/tasks/" + created.id())
        ).body(created);
    }

    @GetMapping
    public ResponseEntity<List<ResponseTaskDto>> findAll(@PathVariable Long userStoryId){
        return ResponseEntity.ok(taskService.getAll(userStoryId));
    }
}
