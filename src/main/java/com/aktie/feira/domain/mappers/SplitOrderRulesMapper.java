package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.order.SlitOrderRulesDTO;
import com.aktie.feira.domain.entities.SplitOrderRulesBO;

public class SplitOrderRulesMapper {

    public static SlitOrderRulesDTO toDTO(SplitOrderRulesBO bo) {
        SlitOrderRulesDTO dto = new SlitOrderRulesDTO();

        dto.setId(bo.getId());
        dto.setAmount(bo.getAmount());
        dto.setProcessingFee(bo.isProcessingFee());
        dto.setRemainderFee(bo.isRemainderFee());
        dto.setChageBackLiable(bo.isChageBackLiable());

        return dto;
    }

    public static SplitOrderRulesBO toBO(SlitOrderRulesDTO dto) {
        return new SplitOrderRulesBO.Builder()
                .withId(dto.getId())
                .withAmount(dto.getAmount())
                .withProcessingFee(dto.isProcessingFee())
                .withRemainderFee(dto.isRemainderFee())
                .withChageBackLiable(dto.isChageBackLiable())
                .build();
    }

}
