package com.ensa.scrum.service.contract;

import com.ensa.scrum.dto.productbacklog.RequestProductBacklogDto;
import com.ensa.scrum.dto.productbacklog.ResponseProductBacklogDto;

import java.util.List;

// Service contract for Product Backlog operations.
public interface IProductBacklogService {
    ResponseProductBacklogDto create(RequestProductBacklogDto dto);

    ResponseProductBacklogDto get(Long productBacklogId);

    List<ResponseProductBacklogDto> getAllForProject(Long projectId);

    ResponseProductBacklogDto update(Long productBacklogId, RequestProductBacklogDto dto);

    void delete(Long productBacklogId);
}
