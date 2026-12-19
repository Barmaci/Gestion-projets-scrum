package com.ensa.scrum.controller;

import com.ensa.scrum.dto.productbacklog.RequestProductBacklogDto;
import com.ensa.scrum.dto.productbacklog.ResponseProductBacklogDto;
import com.ensa.scrum.service.contract.IProductBacklogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/product-backlogs")
@RequiredArgsConstructor
public class ProductBacklogController {

    private final IProductBacklogService productBacklogService;

    @PostMapping
    public ResponseEntity<ResponseProductBacklogDto> create(
            @Valid @RequestBody RequestProductBacklogDto dto) {
        ResponseProductBacklogDto created = productBacklogService.create(dto);

        return ResponseEntity.created(
                URI.create("/product-backlogs/" + created.id())
        ).body(created);
    }

    @GetMapping("/{productBacklogId}")
    public ResponseEntity<ResponseProductBacklogDto> get(@PathVariable Long productBacklogId) {
        return ResponseEntity.ok(productBacklogService.get(productBacklogId));
    }
}
