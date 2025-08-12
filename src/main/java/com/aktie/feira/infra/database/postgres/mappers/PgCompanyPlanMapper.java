package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.CompanyPlanBO;
import com.aktie.feira.domain.vo.CreatedAtVO;
import com.aktie.feira.infra.database.postgres.model.PgCompanyPlan;

/**
 * @author WSpagnol
 */
public class PgCompanyPlanMapper {

    private PgCompanyPlanMapper() {}

    public static PgCompanyPlan toEntity(CompanyPlanBO bo) {
        if (bo == null) {
            return null;
        }

        var entity = new PgCompanyPlan();

        entity.setId(bo.getId());
        entity.setName(bo.getName());
        entity.setDescription(bo.getDescription());
        entity.setType(bo.getType());
        entity.setStatus(bo.getStatus());
        entity.setPercentage(bo.getPercentage());
        entity.setCreatedAt(bo.getCreatedAt().getValue());
        entity.setExpirationTime(bo.getExpirationTime());

        return entity;
    }

    public static CompanyPlanBO toDomain(PgCompanyPlan entity) {
        if (entity == null) {
            return null;
        }

        return new CompanyPlanBO.Builder()
                .withId(entity.getId())
                .withName(entity.getName())
                .withDescription(entity.getDescription())
                .withType(entity.getType())
                .withStatus(entity.getStatus())
                .withPercentage(entity.getPercentage())
                .withExpirationTime(entity.getExpirationTime())
                .withCreatedAt(new CreatedAtVO(entity.getCreatedAt()))
                .build();
    }

}
