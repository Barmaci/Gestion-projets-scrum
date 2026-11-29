package com.ensa.scrum.repository;

import com.ensa.scrum.entity.Epic;
import org.springframework.data.repository.CrudRepository;

public interface EpicRepository extends CrudRepository<Epic, Long> {
}
