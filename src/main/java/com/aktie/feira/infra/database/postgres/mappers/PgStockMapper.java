package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.StockBO;
import com.aktie.feira.infra.database.postgres.model.PgStock;

/**
 * @author WSpagnol
 */
public class PgStockMapper {

    public static PgStock toEntity(StockBO bo) {
        var panache = new PgStock();

        panache.setId(bo.getId());
        panache.setCompany(PgCompanyMapper.toEntity(bo.getCompany()));

        return panache;
    }

    public static StockBO toDomain(PgStock entity) {
        return new StockBO.Builder()
                .withId(entity.getId())
                .withCompany(PgCompanyMapper.toDomain(entity.getCompany()))
                .build();
    }
}
