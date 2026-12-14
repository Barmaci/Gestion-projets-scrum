package com.ensa.scrum.controller;

import com.ensa.scrum.dto.epic.CreateEpicDto;
import com.ensa.scrum.dto.epic.ResponseEpicDto;
import com.ensa.scrum.service.contract.IEpicService;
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
@RequestMapping("/product-backlogs/{productBacklogId}/epics")
@RequiredArgsConstructor
public class EpicController {

    private final IEpicService epicService;

    @PostMapping
    public ResponseEntity<ResponseEpicDto> create(
            @PathVariable Long productBacklogId,
            @Valid @RequestBody CreateEpicDto dto) {
        ResponseEpicDto created = epicService.createEpic(productBacklogId, dto);

        return ResponseEntity.created(
                URI.create("/product-backlogs/" + productBacklogId + "/epics/" + created.id())
        ).body(created);
    }
}
