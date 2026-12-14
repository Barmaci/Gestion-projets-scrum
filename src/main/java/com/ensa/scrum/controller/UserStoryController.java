package com.ensa.scrum.controller;

import com.ensa.scrum.dto.userstory.CreateUserStoryDto;
import com.ensa.scrum.dto.userstory.ResponseUserStoryDto;
import com.ensa.scrum.service.contract.IUserStoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/product-backlogs/{productBacklogId}/user-stories")
@RequiredArgsConstructor
public class UserStoryController {

    private final IUserStoryService userStoryService;

    @PostMapping
    public ResponseEntity<ResponseUserStoryDto> create(
            @PathVariable Long productBacklogId,
            @Valid @RequestBody CreateUserStoryDto dto) {
        ResponseUserStoryDto created = userStoryService.create(productBacklogId, dto);

        return ResponseEntity.created(
                URI.create("/product-backlogs/" + productBacklogId + "/user-stories/" + created.id())
        ).body(created);
    }
}
