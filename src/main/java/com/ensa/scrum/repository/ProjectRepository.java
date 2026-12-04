package com.ensa.scrum.repository;

import com.ensa.scrum.entity.Project;
import org.springframework.data.repository.CrudRepository;


public interface ProjectRepository extends CrudRepository<Project, Long> {
}
