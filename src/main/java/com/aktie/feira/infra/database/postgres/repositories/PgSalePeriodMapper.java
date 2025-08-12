package com.aktie.feira.infra.database.postgres.repositories;

import com.aktie.feira.domain.entities.SalePeriodBO;
import com.aktie.feira.infra.database.postgres.mappers.PgCompanyMapper;
import com.aktie.feira.infra.database.postgres.mappers.PgFairMapper;
import com.aktie.feira.infra.database.postgres.model.PgSalePeriod;

/**
 * @author WSpagnol
 */
public class PgSalePeriodMapper {

    public static PgSalePeriod toEntity(SalePeriodBO bo) {
        var panache = new PgSalePeriod();

        panache.setId(bo.getId());
        panache.setFair(PgFairMapper.toEntity(bo.getFair()));
        panache.setCompany(PgCompanyMapper.toEntity(bo.getCompany()));
        panache.setStartAt(bo.getStartAt());
        panache.setEndAt(bo.getEndAt());

        return panache;
    }

    public static SalePeriodBO toDomain(PgSalePeriod entity) {
        return new SalePeriodBO.Builder()
                .withId(entity.getId())
                .withFair(PgFairMapper.toDomain(entity.getFair()))
                .withCompany(PgCompanyMapper.toDomain(entity.getCompany()))
                .withStartAt(entity.getStartAt())
                .withEndAt(entity.getEndAt())
                .build();
    }
}
