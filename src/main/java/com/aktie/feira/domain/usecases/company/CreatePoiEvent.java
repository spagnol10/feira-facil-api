package com.aktie.feira.domain.usecases.company;

import com.aktie.feira.domain.dtos.acquirer.PoiEventDTO;
import com.aktie.feira.domain.entities.PoiEventBO;
import com.aktie.feira.domain.mappers.PoiEventMapper;
import com.aktie.feira.domain.repositories.IPoiEventRepository;

/**
 * @author WSpagnol
 */
public class CreatePoiEvent {

    private IPoiEventRepository repository;

    public CreatePoiEvent(IPoiEventRepository repository) {
        this.repository = repository;
    }

    public PoiEventDTO execute(PoiEventDTO dto) {
        PoiEventBO bo = PoiEventMapper.toBO(dto);

        repository.createPoiEvent(bo);

        return PoiEventMapper.toDTO(bo);
    }

}
