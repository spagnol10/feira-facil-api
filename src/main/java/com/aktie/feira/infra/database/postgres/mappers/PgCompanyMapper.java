package com.aktie.feira.infra.database.postgres.mappers;

import java.util.stream.Collectors;

import com.aktie.feira.domain.entities.CompanyBO;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.database.postgres.model.PgCompany;

/**
 * @author WSpagnol
 */
public class PgCompanyMapper {

    public static PgCompany toEntity(CompanyBO bo) {
        var fairs = ListUtil.stream(bo.getFairs())
                .map(PgFairMapper::toEntity)
                .collect(Collectors.toList());
        var plans = ListUtil.stream(bo.getPlans())
                .map(PgCompanyPlanMapper::toEntity)
                .collect(Collectors.toList());

        var entity = new PgCompany();
        entity.setId(bo.getId().getValue());
        entity.setCompanyName(bo.getCompanyName());
        entity.setTradingName(bo.getTradingName());
        entity.setPhone(bo.getPhone());
        entity.setEmail(bo.getEmail());
        entity.setAnnualRevenue(bo.getAnnualRevenue());
        entity.setDocument(bo.getDocument());
        entity.setAddress(PgAddressMapper.toEntity(bo.getAddress()));
        entity.setFairs(fairs);
        // Evita a referência circular
        entity.setAcquirerConfig(PgAcquirerConfigMapper.toEntity(bo.getAquirerConfig(), entity));
        entity.setDisabledAt(bo.getDisabledAt());
        entity.setOwner(PgCompanyOwnerMapper.toEntity(bo.getOwner()));
        entity.setOrganization(bo.isOrganization());

        plans.forEach(item -> item.setCompany(entity));

        entity.setPlans(plans);

        return entity;
    }

    public static CompanyBO toDomain(PgCompany entity) {
        var fairs = ListUtil.stream(entity.getFairs())
                .map(PgFairMapper::toDomain)
                .collect(Collectors.toList());
        var plans = ListUtil.stream(entity.getPlans())
                .map(PgCompanyPlanMapper::toDomain)
                .collect(Collectors.toList());

        var companyBuilder = new CompanyBO.Builder()
                .withId(new UuidVO(entity.getId().toString()))
                .withCompanyName(entity.getCompanyName())
                .withTradingName(entity.getTradingName())
                .withPhone(entity.getPhone())
                .withEmail(entity.getEmail())
                .withAnnualRevenue(entity.getAnnualRevenue())
                .withDocument(entity.getDocument())
                .withAddress(PgAddressMapper.toDomain(entity.getAddress()))
                .withFairs(fairs)
                .withOwner(PgCompanyOwnerMapper.toDomain(entity.getOwner()))
                .withActive(entity.isActive())
                .withOrganization(entity.isOrganization())
                .withPlans(plans)
                .withDisabledAt(entity.getDisabledAt());

        // Evita a referência circular
        companyBuilder
                .withAquirerConfig(PgAcquirerConfigMapper.toDomain(entity.getAcquirerConfig(), companyBuilder.build()));

        return companyBuilder.build();
    }

}