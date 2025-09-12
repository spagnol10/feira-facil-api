package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.StockMovementBO;
import com.aktie.feira.infra.database.postgres.model.PgStockMovement;

/**
 * @author WSpagnol
 */
public class PgStockMovementMapper {

    public static PgStockMovement toEntity(StockMovementBO bo) {
        var entity = new PgStockMovement();

        entity.setId(bo.getId());
        entity.setType(bo.getType());
//        entity.setCategory(bo.getCategory());
        entity.setProduct(PgProductMapper.toEntity(bo.getProduct()));
        entity.setQuantity(bo.getQuantity());
        entity.setBalance(bo.getBalance());
        entity.setStock(PgStockMapper.toEntity(bo.getStock()));
        entity.setCreatedAt(bo.getCreatedAt());

        return entity;
    }

    public static StockMovementBO toDomain(PgStockMovement entity) {

        return new StockMovementBO.Builder()
                .withId(entity.getId())
                .withType(entity.getType())
//                .withCategory(entity.getCategory())
                .withProduct(PgProductMapper.toDomain(entity.getProduct()))
                .withBalance(entity.getBalance())
                .withStock(PgStockMapper.toDomain(entity.getStock()))
                .withQuantity(entity.getQuantity())
                .withCreatedAt(entity.getCreatedAt())
                .build();
    }
}
