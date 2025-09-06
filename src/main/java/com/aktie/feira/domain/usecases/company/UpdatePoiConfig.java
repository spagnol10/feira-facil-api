package com.aktie.feira.domain.usecases.company;

import com.aktie.feira.domain.dtos.acquirer.PoiConfigDTO;
import com.aktie.feira.domain.entities.PoiConfigBO;
import com.aktie.feira.domain.mappers.PoiConfigMapper;
import com.aktie.feira.domain.repositories.IPoiConfigRepository;

/**
 * @author WSpagnol
 */
public class UpdatePoiConfig {

    private IPoiConfigRepository repository;

    public UpdatePoiConfig(IPoiConfigRepository repository) {
        this.repository = repository;
    }

    public PoiConfigDTO execute(PoiConfigDTO dto) {
        PoiConfigBO bo = PoiConfigMapper.toBO(dto);

        repository.mergePoiConfig(bo);

        return PoiConfigMapper.toDTO(bo);
    }
}
