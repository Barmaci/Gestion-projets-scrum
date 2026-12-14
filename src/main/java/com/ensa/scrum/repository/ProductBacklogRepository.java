package com.ensa.scrum.repository;

import com.ensa.scrum.entity.ProductBacklog;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface ProductBacklogRepository extends CrudRepository<ProductBacklog, Long> {
    public Optional<ProductBacklog> findByName(String name);
    public List<ProductBacklog> findByProjectId(Long projectId);
}
