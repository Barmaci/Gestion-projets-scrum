package com.ensa.scrum.repository;

import com.ensa.scrum.entity.Epic;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface EpicRepository extends CrudRepository<Epic, Long> {
    Optional<Epic> findByIdAndProductBacklogId(Long id, Long productBacklogId);

    Optional<Epic> findByProductBacklogIdAndDefaultEpicTrue(Long backlogId);

    List<Epic> findByProductBacklogId(Long productBacklogId);

    boolean existsByProductBacklogId(Long productBacklogId);

    long countByProductBacklogId(Long productBacklogId);
}
