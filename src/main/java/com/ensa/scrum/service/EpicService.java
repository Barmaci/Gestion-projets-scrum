package com.ensa.scrum.service;

import com.ensa.scrum.dto.epic.CreateEpicDto;
import com.ensa.scrum.dto.epic.ResponseEpicDto;
import com.ensa.scrum.entity.Epic;
import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.mapper.EpicMapper;
import com.ensa.scrum.repository.EpicRepository;
import com.ensa.scrum.repository.ProductBacklogRepository;
import com.ensa.scrum.repository.UserStoryRepository;
import com.ensa.scrum.service.contract.IEpicService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
// Business service for Epic CRUD and Product Backlog validation.

@Service
@RequiredArgsConstructor
public class EpicService implements IEpicService {
    private final EpicRepository epicRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final EpicMapper mapper;
    private final UserStoryRepository userStoryRepository;


    // Method pour creer un epic et y associer a un product backlog
    // Creates a new resource.
    @Override
    @Transactional
    public ResponseEpicDto createEpic(Long backlogId, CreateEpicDto dto){
        ProductBacklog productBacklog = productBacklogRepository
                .findById(backlogId)
                .orElseThrow(() -> new RuntimeException("Product backlog Not found!"));

        Epic epic = Epic.builder()
                .title(dto.title())
                .description(dto.description())
                .productBacklog(productBacklog)
                .defaultEpic(false)
                .build();

        return mapper.toResponseEpicDto(epicRepository.save(epic));
    }

    // Returns all matching resources.
    @Override
    @Transactional(readOnly = true)
    public List<ResponseEpicDto> getAll(Long backlogId) {
        Optional.of(backlogId)
                .filter(productBacklogRepository::existsById)
                .orElseThrow(() -> new IllegalArgumentException("Product backlog not found"));
        return epicRepository.findByProductBacklogId(backlogId).stream()
                .map(mapper::toResponseEpicDto)
                .toList();
    }

    // Returns one resource for the given identifiers.
    @Override
    @Transactional(readOnly = true)
    public ResponseEpicDto get(Long backlogId, Long epicId) {
        Epic epic = epicRepository.findByIdAndProductBacklogId(epicId, backlogId)
                .orElseThrow(() -> new IllegalArgumentException("Epic not found in product backlog"));
        return mapper.toResponseEpicDto(epic);
    }

    // Updates an existing resource.
    @Override
    @Transactional
    public ResponseEpicDto update(Long backlogId, Long epicId, CreateEpicDto dto) {
        Epic epic = epicRepository.findByIdAndProductBacklogId(epicId, backlogId)
                .orElseThrow(() -> new IllegalArgumentException("Epic not found in product backlog"));
        epic.setTitle(dto.title());
        epic.setDescription(dto.description());
        return mapper.toResponseEpicDto(epicRepository.save(epic));
    }

    // Deletes an existing resource.
    @Override
    @Transactional
    public void delete(Long backlogId, Long epicId) {
        Epic epic = epicRepository.findByIdAndProductBacklogId(epicId, backlogId)
                .orElseThrow(() -> new IllegalArgumentException("Epic not found in product backlog"));

        Optional.ofNullable(epic.getDefaultEpic())
                .filter(Boolean.TRUE::equals)
                .ifPresent(defaultEpic -> {
                    throw new IllegalStateException("The default Epic cannot be deleted");
                });

        userStoryRepository.findByEpicId(epicId)
                .stream()
                .findAny()
                .ifPresent(story -> {
                    throw new IllegalStateException("An Epic with User Stories cannot be deleted");
                });
        epicRepository.delete(epic);
    }
}
