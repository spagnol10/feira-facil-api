package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.acquirer.TransferConfigDTO;
import com.aktie.feira.domain.entities.TransferConfigBO;

/**
 * @author WSpagnol
 */
public class TransferConfigMapper {
    public static TransferConfigDTO toDTO(TransferConfigBO bo) {
        var dto = new TransferConfigDTO();

        dto.setId(bo.getId());
        dto.setEnabled(bo.isEnabled());
        dto.setTransferInterval(bo.getTransferInterval());
        dto.setTransferDay(bo.getTransferDay());
        dto.setUpdatedAt(bo.getUpdatedAt());

        return dto;
    }

    public static TransferConfigBO toBO(TransferConfigDTO dto) {
        return new TransferConfigBO.Builder()
                .withId(dto.getId())
                .withEnabled(dto.isEnabled())
                .withTransferInterval(dto.getTransferInterval())
                .withTransferDay(dto.getTransferDay())
                .withUpdatedAt(dto.getUpdatedAt())
                .build();
    }
}
