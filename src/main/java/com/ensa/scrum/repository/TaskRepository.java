package com.ensa.scrum.repository;

import com.ensa.scrum.entity.Task;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface TaskRepository extends CrudRepository<Task, Long> {
    List<Task> findByUserStoryId(Long userStoryId);
    boolean existsByUserStoryId(Long userStoryId);
}
