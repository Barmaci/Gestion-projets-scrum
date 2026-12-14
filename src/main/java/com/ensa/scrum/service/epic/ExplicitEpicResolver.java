package com.ensa.scrum.service.epic;

import com.ensa.scrum.entity.Epic;
import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.repository.EpicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ExplicitEpicResolver implements EpicResolver {

    private final EpicRepository epicRepository;

    @Override
    public boolean supports(Optional<Long> epicId) {
        return epicId.isPresent();
    }

    @Override
    public Epic resolve(ProductBacklog productBacklog, Optional<Long> epicId) {
        return epicRepository.findById(epicId.orElseThrow(() ->
                        new IllegalStateException("Explicit epic resolution requires an epic id")))
                .filter(epic -> epic.getProductBacklog().getId().equals(productBacklog.getId()))
                .orElseThrow(() -> new IllegalArgumentException("Epic not found in this product backlog"));
    }
}
