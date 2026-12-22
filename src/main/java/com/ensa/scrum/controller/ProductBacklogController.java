package com.ensa.scrum.controller;

import com.ensa.scrum.dto.productbacklog.RequestProductBacklogDto;
import com.ensa.scrum.dto.productbacklog.ResponseProductBacklogDto;
import com.ensa.scrum.service.contract.IProductBacklogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
// REST controller for creating and managing Product Backlogs.

@RestController
@RequestMapping("/product-backlogs")
@RequiredArgsConstructor
public class ProductBacklogController {

    private final IProductBacklogService productBacklogService;

    @PostMapping
    @PreAuthorize("@projectAuthorizationService.hasRole(authentication.principal.id, #dto.projectId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<ResponseProductBacklogDto> create(
            @Valid @RequestBody RequestProductBacklogDto dto) {
        ResponseProductBacklogDto created = productBacklogService.create(dto);

        return ResponseEntity.created(
                URI.create("/product-backlogs/" + created.id())
        ).body(created);
    }

    // Returns one resource for the given identifiers.
    @GetMapping("/{productBacklogId}")
    @PreAuthorize("@projectAuthorizationService.isMemberForBacklog(authentication.principal.id, #productBacklogId)")
    public ResponseEntity<ResponseProductBacklogDto> get(@PathVariable Long productBacklogId) {
        return ResponseEntity.ok(productBacklogService.get(productBacklogId));
    }

    @PutMapping("/{productBacklogId}")
    @PreAuthorize("@projectAuthorizationService.hasRoleInBacklog(authentication.principal.id, #productBacklogId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<ResponseProductBacklogDto> update(
            @PathVariable Long productBacklogId,
            @Valid @RequestBody RequestProductBacklogDto dto) {
        return ResponseEntity.ok(productBacklogService.update(productBacklogId, dto));
    }

    // Deletes an existing resource.
    @DeleteMapping("/{productBacklogId}")
    @PreAuthorize("@projectAuthorizationService.hasRoleInBacklog(authentication.principal.id, #productBacklogId, T(com.ensa.scrum.entity.ProjectRole).PRODUCT_OWNER)")
    public ResponseEntity<Void> delete(@PathVariable Long productBacklogId) {
        productBacklogService.delete(productBacklogId);
        return ResponseEntity.noContent().build();
    }
}
