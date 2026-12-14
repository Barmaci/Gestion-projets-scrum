package com.ensa.scrum.service.epic;

import com.ensa.scrum.entity.Epic;
import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.repository.EpicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class DefaultEpicResolver implements EpicResolver {

    private static final String DEFAULT_EPIC_TITLE = "Sans epic";
    private static final String DEFAULT_EPIC_DESCRIPTION =
            "Epic par défaut pour les user stories sans epic";

    private final EpicRepository epicRepository;

    @Override
    public boolean supports(Optional<Long> epicId) {
        return epicId.isEmpty();
    }

    @Override
    public Epic resolve(ProductBacklog productBacklog, Optional<Long> epicId) {
        return epicRepository
                .findByProductBacklogIdAndTitleIgnoreCase(productBacklog.getId(), DEFAULT_EPIC_TITLE)
                .orElseGet(() -> epicRepository.save(
                        Epic.builder()
                                .title(DEFAULT_EPIC_TITLE)
                                .description(DEFAULT_EPIC_DESCRIPTION)
                                .productBacklog(productBacklog)
                                .build()));
    }
}
