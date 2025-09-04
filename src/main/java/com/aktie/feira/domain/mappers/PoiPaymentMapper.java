package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.acquirer.PoiPaymentDTO;
import com.aktie.feira.domain.entities.PoiPaymentBO;

/**
 * @author WSpagnol
 */
public class PoiPaymentMapper {

    public static PoiPaymentDTO toDTO(PoiPaymentBO bo) {
        if (bo == null) {
            return null;
        }

        var dto = new PoiPaymentDTO();

        dto.setId(bo.getId());
        dto.setAcquirerOrderId(bo.getAcquirerOrderId());
        dto.setClosed(bo.getClosed());
        dto.setDeviceSerialNumber(bo.getDeviceSerialNumber());
        dto.setDisplayName(bo.getDisplayName());
        dto.setCreatedAt(bo.getCreatedAt());
        dto.setCardTransaction(CardTransactionMapper.toDTO(bo.getCardTransaction()));

        return dto;
    }

    public static PoiPaymentBO toBO(PoiPaymentDTO dto) {
        if (dto == null) {
            return null;
        }

        return new PoiPaymentBO.Builder()
                .withId(dto.getId())
                .withAcquirerOrderId(dto.getAcquirerOrderId())
                .withClosed(dto.getClosed())
                .withDeviceSerialNumber(dto.getDeviceSerialNumber())
                .withDisplayName(dto.getDisplayName())
                .withCreatedAt(dto.getCreatedAt())
                .withCardTransaction(CardTransactionMapper.toBO(dto.getCardTransaction()))
                .build();
    }
}