package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.backlog.CreateProductBacklogDto;
import com.ensa.scrum.dto.backlog.ResponseProductBacklogDto;

import java.util.List;

public interface IProductBacklogService {

    public ResponseProductBacklogDto create(Long projectId, CreateProductBacklogDto dto);
    public ResponseProductBacklogDto get(Long productBacklogId);
    public List<ResponseProductBacklogDto> getAllForProject(Long projectId);
}
