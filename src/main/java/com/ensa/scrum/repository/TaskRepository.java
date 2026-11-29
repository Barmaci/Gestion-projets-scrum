package com.ensa.scrum.repository;

import com.ensa.scrum.entity.Task;
import org.springframework.data.repository.CrudRepository;

public interface TaskRepository extends CrudRepository<Task, Long> {
}
