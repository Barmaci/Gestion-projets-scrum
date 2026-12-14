package com.ensa.scrum.repository;

import com.ensa.scrum.entity.Epic;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface EpicRepository extends CrudRepository<Epic, Long> {
    Optional<Epic> findByProductBacklogIdAndTitleIgnoreCase(Long productBacklogId, String title);
}
