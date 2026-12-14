package com.ensa.scrum.controller;

import com.ensa.scrum.dto.backlog.ResponseProductBacklogDto;
import com.ensa.scrum.service.contract.IProductBacklogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product-backlogs")
@RequiredArgsConstructor
public class ProductBacklogController {

    private final IProductBacklogService productBacklogService;

    @GetMapping("/{productBacklogId}")
    public ResponseEntity<ResponseProductBacklogDto> get(@PathVariable Long productBacklogId) {
        return ResponseEntity.ok(productBacklogService.get(productBacklogId));
    }
}
