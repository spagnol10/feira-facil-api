package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.CompanyBO;
import com.aktie.feira.domain.entities.CompanySplitBO;
import com.aktie.feira.infra.database.postgres.model.PgCompany;
import com.aktie.feira.infra.database.postgres.model.PgCompanySplit;

public class PgCompanySplitMapper {

    private PgCompanySplitMapper() {
    }

    public static PgCompanySplit toEntity(CompanySplitBO bo) {
        final PgCompanySplit entity = new PgCompanySplit();

        final PgCompany companyEntity = PgCompanyMapper.toEntity(bo.getCompanyBO());
        entity.setId(bo.getId());
        entity.setCompany(companyEntity);
        entity.setAcquirerId(bo.getAcquirerId());
        entity.setExpirationDate(bo.getExpirationDate());
        entity.setPercentage(bo.getPercentage());
        return entity;
    }

    public static CompanySplitBO toDomain(PgCompanySplit entity) {
        final CompanyBO companyBO = PgCompanyMapper.toDomain(entity.getCompany());
        return CompanySplitBO.builder()
                .id(entity.getId())
                .companyBO(companyBO)
                .expirationDate(entity.getExpirationDate())
                .acquirerId(entity.getAcquirerId())
                .percentage(entity.getPercentage())
                .build();
    }
}
