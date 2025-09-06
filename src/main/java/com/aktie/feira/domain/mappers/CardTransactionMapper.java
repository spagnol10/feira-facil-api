package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.acquirer.CardTransactionDTO;
import com.aktie.feira.domain.entities.CardTransactionBO;

/**
 * @author WSpagnol
 */
public class CardTransactionMapper {

    public static CardTransactionDTO toDTO(CardTransactionBO bo) {
        if (bo == null) {
            return null;
        }

        var dto = new CardTransactionDTO();

        dto.setId(bo.getId());
        dto.setHookId(bo.getHookId());
        dto.setAcquirerChargeId(bo.getAcquirerChargeId());
        dto.setAmount(bo.getAmount());
        dto.setStatus(bo.getStatus());
        dto.setCardBrand(bo.getCardBrand());
        dto.setHolderName(bo.getHolderName());
        dto.setAuthCode(bo.getAuthCode());
        dto.setNsu(bo.getNsu());
        dto.setTransactionDate(bo.getTransactionDate());
        dto.setCancelDate(bo.getCancelDate());

        return dto;
    }

    public static CardTransactionBO toBO(CardTransactionDTO dto) {
        if (dto == null) {
            return null;
        }

        return new CardTransactionBO.Builder()
                .withId(dto.getId())
                .withHookId(dto.getHookId())
                .withAcquirerChargeId(dto.getAcquirerChargeId())
                .withAmount(dto.getAmount())
                .withStatus(dto.getStatus())
                .withCardBrand(dto.getCardBrand())
                .withHolderName(dto.getHolderName())
                .withAuthCode(dto.getAuthCode())
                .withNsu(dto.getNsu())
                .withTransactionDate(dto.getTransactionDate())
                .withCancelDate(dto.getCancelDate())
                .build();
    }
}