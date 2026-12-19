package com.ensa.scrum.service;

import com.ensa.scrum.dto.epic.CreateEpicDto;
import com.ensa.scrum.dto.epic.ResponseEpicDto;
import com.ensa.scrum.entity.Epic;
import com.ensa.scrum.entity.ProductBacklog;
import com.ensa.scrum.mapper.EpicMapper;
import com.ensa.scrum.repository.EpicRepository;
import com.ensa.scrum.repository.ProductBacklogRepository;
import com.ensa.scrum.service.contract.IEpicService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EpicService implements IEpicService {
    private final EpicRepository epicRepository;
    private final ProductBacklogRepository productBacklogRepository;
    private final EpicMapper mapper;


    // Method pour creer un epic et y associer a un product backlog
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
}
