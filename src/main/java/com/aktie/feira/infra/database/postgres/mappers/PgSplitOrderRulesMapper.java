package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.SplitOrderRulesBO;
import com.aktie.feira.infra.database.postgres.model.PgSlpitOrderRules;

public class PgSplitOrderRulesMapper {

    public static PgSlpitOrderRules toEntity(SplitOrderRulesBO bo) {
        var dto = new PgSlpitOrderRules();

        dto.setId(bo.getId());
        dto.setAmount(bo.getAmount());
        dto.setProcessingFee(bo.isProcessingFee());
        dto.setRemainderFee(bo.isRemainderFee());
        dto.setChageBackLiable(bo.isChageBackLiable());

        return dto;
    }

    public static SplitOrderRulesBO toDomain(PgSlpitOrderRules dto) {
        return new SplitOrderRulesBO.Builder()
                .withId(dto.getId())
                .withAmount(dto.getAmount())
                .withProcessingFee(dto.isProcessingFee())
                .withRemainderFee(dto.isRemainderFee())
                .withChageBackLiable(dto.isChageBackLiable())
                .build();
    }

}
