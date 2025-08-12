package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.SplitOrderBO;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.infra.database.postgres.model.PgSplitOrder;

import java.util.stream.Collectors;

public class PgSplitOrderMapper {

    public static PgSplitOrder toEntity(SplitOrderBO bo) {
        var splitOrderRulesBOList = ListUtil.stream(bo.getRules())
                .map(PgSplitOrderRulesMapper::toEntity)
                .collect(Collectors.toList());

        var entity = new PgSplitOrder();

        entity.setId(bo.getId());
        entity.setSoftwareFeePercentage(bo.getSoftwareFeeProcentage());
        entity.setCompany(PgCompanyMapper.toEntity(bo.getCompany()));
        entity.setStartContractDate(bo.getStartContractDate());
        entity.setRules(splitOrderRulesBOList);

        return entity;
    }

    public static SplitOrderBO toDomain(PgSplitOrder entity) {
        var splitOrderRulesBOList = ListUtil.stream(entity.getRules())
                .map(PgSplitOrderRulesMapper::toDomain)
                .collect(Collectors.toList());

        return new SplitOrderBO.Builder()
                .withId(entity.getId())
                .withCompany(PgCompanyMapper.toDomain(entity.getCompany()))
                .withStartContractDate(entity.getStartContractDate())
                .withRules(splitOrderRulesBOList)
                .withSoftwareFeeProcentage(entity.getSoftwareFeePercentage())
                .build();
    }
}
