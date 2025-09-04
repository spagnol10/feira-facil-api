package com.aktie.feira.domain.usecases.company;

import com.aktie.feira.domain.dtos.acquirer.AntecipationConfigDTO;
import com.aktie.feira.domain.entities.AnticipationConfigBO;
import com.aktie.feira.domain.mappers.AnticipationConfigMapper;
import com.aktie.feira.domain.repositories.IAnticipationConfig;

/**
 * @author WSpagnol
 */
public class UpdateAnticipationConfig {

    private IAnticipationConfig repository;

    public UpdateAnticipationConfig(IAnticipationConfig repository) {
        this.repository = repository;
    }

    public AntecipationConfigDTO execute(AntecipationConfigDTO dto) {
        AnticipationConfigBO bo = AnticipationConfigMapper.toBO(dto);

        bo.validateIndoUpdate(
                dto.getId(),
                dto.isEnabled(),
                dto.getVolumePercentage(),
                dto.getDays());

        repository.mergeAntecipationConfig(bo);

        return AnticipationConfigMapper.toDTO(bo);
    }
}
