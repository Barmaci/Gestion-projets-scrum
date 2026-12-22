package com.ensa.scrum.repository;

import com.ensa.scrum.entity.SprintBacklog;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface SprintBacklogRepository extends CrudRepository<SprintBacklog, Long> {
    List<SprintBacklog> findByProjectId(Long projectId);
}
