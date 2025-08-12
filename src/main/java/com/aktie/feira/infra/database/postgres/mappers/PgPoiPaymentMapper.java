package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.PoiPaymentBO;
import com.aktie.feira.infra.database.postgres.model.PgPoiPayment;

/**
 * @author WSpagnol
 */
public class PgPoiPaymentMapper {

    public static PgPoiPayment toEntity(PoiPaymentBO bo) {
        var entity = new PgPoiPayment();

        entity.setId(bo.getId());
        entity.setAcquirerOrderId(bo.getAcquirerOrderId());
        entity.setClosed(bo.getClosed());
        entity.setDeviceSerialNumber(bo.getDeviceSerialNumber());
        entity.setDisplayName(bo.getDisplayName());
        entity.setInstalments(bo.getInstalments());
        entity.setCardTransaction(PgCardTransactionMapper.toEntity(entity, bo.getCardTransaction()));

        return entity;
    }

    public static PoiPaymentBO toDomain(PgPoiPayment entity) {

        return new PoiPaymentBO.Builder()
                .withId(entity.getId())
                .withAcquirerOrderId(entity.getAcquirerOrderId())
                .withClosed(entity.getClosed())
                .withDeviceSerialNumber(entity.getDeviceSerialNumber())
                .withDisplayName(entity.getDisplayName())
                .withInstalments(entity.getInstalments())
                .withCardTransaction(PgCardTransactionMapper.toDomain(entity.getCardTransaction()))
                .build();
    }
}