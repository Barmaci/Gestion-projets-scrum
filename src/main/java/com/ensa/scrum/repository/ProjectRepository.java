package com.ensa.scrum.repository;

import com.ensa.scrum.entity.Project;
import org.springframework.data.repository.CrudRepository;

import java.util.List;


public interface ProjectRepository extends CrudRepository<Project, Long> {
    List<Project> findAll();
}
