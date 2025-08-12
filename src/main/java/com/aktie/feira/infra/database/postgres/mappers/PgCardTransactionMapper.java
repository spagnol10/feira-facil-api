package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.CardTransactionBO;
import com.aktie.feira.infra.database.postgres.model.PgCardTransaction;
import com.aktie.feira.infra.database.postgres.model.PgPoiPayment;

/**
 * @author WSpagnol
 */
public class PgCardTransactionMapper {

    public static PgCardTransaction toEntity(PgPoiPayment poiEntity, CardTransactionBO bo) {
        if (bo == null) {
            return null;
        }

        var entity = new PgCardTransaction();

        entity.setId(bo.getId());
        entity.setHookId(bo.getHookId());
        entity.setAcquirerChargeId(bo.getAcquirerChargeId());
        entity.setAmount(bo.getAmount());
        entity.setStatus(bo.getStatus());
        entity.setCardBrand(bo.getCardBrand());
        entity.setHolderName(bo.getHolderName());
        entity.setAuthCode(bo.getAuthCode());
        entity.setNsu(bo.getNsu());
        entity.setTransactionDate(bo.getTransactionDate());
        entity.setCancelDate(bo.getCancelDate());
        entity.setPoiPayment(poiEntity);

        return entity;
    }

    public static CardTransactionBO toDomain(PgCardTransaction entity) {
        if (entity == null) {
            return null;
        }

        return new CardTransactionBO.Builder()
                .withId(entity.getId())
                .withHookId(entity.getHookId())
                .withAcquirerChargeId(entity.getAcquirerChargeId())
                .withAmount(entity.getAmount())
                .withStatus(entity.getStatus())
                .withCardBrand(entity.getCardBrand())
                .withHolderName(entity.getHolderName())
                .withAuthCode(entity.getAuthCode())
                .withNsu(entity.getNsu())
                .withTransactionDate(entity.getTransactionDate())
                .withCancelDate(entity.getCancelDate())
                .build();
    }
}