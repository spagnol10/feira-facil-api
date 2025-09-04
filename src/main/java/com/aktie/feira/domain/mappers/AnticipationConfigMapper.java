package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.acquirer.AntecipationConfigDTO;
import com.aktie.feira.domain.entities.AnticipationConfigBO;

/**
 * @author WSpagnol
 */
public class AnticipationConfigMapper {
    public static AntecipationConfigDTO toDTO(AnticipationConfigBO bo) {
        var dto = new AntecipationConfigDTO();

        dto.setId(bo.getId());
        dto.setEnabled(bo.isEnabled());
        dto.setVolumePercentage(bo.getVolumePercentage());
        dto.setDays(bo.getDays());
        dto.setUpdatedAt(bo.getUpdatedAt());

        return dto;
    }

    public static AnticipationConfigBO toBO(AntecipationConfigDTO dto) {
        return new AnticipationConfigBO.Builder()
                .withId(dto.getId())
                .withEnabled(dto.isEnabled())
                .withVolumePercentage(dto.getVolumePercentage())
                .withDays(dto.getDays())
                .withUpdatedAt(dto.getUpdatedAt())
                .build();
    }
}
