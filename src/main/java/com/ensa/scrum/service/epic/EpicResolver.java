package com.ensa.scrum.service.epic;

import com.ensa.scrum.entity.Epic;
import com.ensa.scrum.entity.ProductBacklog;

import java.util.Optional;

public interface EpicResolver {
    boolean supports(Optional<Long> epicId);

    Epic resolve(ProductBacklog productBacklog, Optional<Long> epicId);
}
