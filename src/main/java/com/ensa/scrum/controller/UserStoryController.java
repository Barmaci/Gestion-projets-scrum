package com.ensa.scrum.controller;

import com.ensa.scrum.dto.userstory.CreateUserStoryDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;
import com.ensa.scrum.service.contract.IUserStoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/product-backlogs/{productBacklogId}")
@RequiredArgsConstructor
public class UserStoryController {

    private final IUserStoryService userStoryService;

    @GetMapping("/epics/{epicId}/user-stories")
    public ResponseEntity<List<ResponseUserStoryDto>> readAll(
            @PathVariable Long productBacklogId,
            @PathVariable Long epicId) {
        return ResponseEntity.ok(userStoryService.findAllByEpic(productBacklogId, epicId));
    }

    @PostMapping("/epics/{epicId}/user-stories")
    public ResponseEntity<ResponseUserStoryDto> create(
            @PathVariable Long productBacklogId,
            @PathVariable Long epicId,
            @Valid @RequestBody CreateUserStoryDto dto) {

        ResponseUserStoryDto created = userStoryService.create(productBacklogId, epicId, dto);

        return ResponseEntity.created(
                URI.create("/product-backlogs/" + productBacklogId
                        + "/epics/" + epicId
                        + "/user-stories/" + created.id())
        ).body(created);
    }
    @PatchMapping("/{userStoryId}/in-progress")
    public ResponseEntity<ResponseUserStoryDto> startProgress(@PathVariable Long userStoryId) {
        return ResponseEntity.ok(userStoryService.startProgress(userStoryId));
    }

    @PatchMapping("/{userStoryId}/blocked")
    public ResponseEntity<ResponseUserStoryDto> block(@PathVariable Long userStoryId) {
        return ResponseEntity.ok(userStoryService.block(userStoryId));
    }

    @PatchMapping("/{userStoryId}/in-test")
    public ResponseEntity<ResponseUserStoryDto> sendToTest(@PathVariable Long userStoryId) {
        return ResponseEntity.ok(userStoryService.sendToTest(userStoryId));
    }

    @PatchMapping("/{userStoryId}/tested")
    public ResponseEntity<ResponseUserStoryDto> markTested(@PathVariable Long userStoryId) {
        return ResponseEntity.ok(userStoryService.markTested(userStoryId));
    }

    @PatchMapping("/{userStoryId}/done")
    public ResponseEntity<ResponseUserStoryDto> complete(@PathVariable Long userStoryId) {
        return ResponseEntity.ok(userStoryService.complete(userStoryId));
    }

}
