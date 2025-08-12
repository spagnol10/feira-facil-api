package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.OrderPaymentBO;
import com.aktie.feira.infra.database.postgres.model.PgOrderPayment;

/**
 * @author WSpagnol
 */
public class PgOrderPaymentMapper {

    public static PgOrderPayment toEntity(OrderPaymentBO bo) {
        var entity = new PgOrderPayment();

        entity.setId(bo.getId());
        entity.setPaymentType(bo.getPaymentType());
        entity.setStatus(bo.getStatus());
        entity.setReversedAt(bo.getReversedAt());
        entity.setWaiverAt(bo.getWaiverAt());
        entity.setPaidAt(bo.getPaidAt());

        if (bo.getPoiPayment() != null) {
            entity.setPoiPayment(PgPoiPaymentMapper.toEntity(bo.getPoiPayment()));
        }

        return entity;
    }

    public static OrderPaymentBO toDomain(PgOrderPayment entity) {

        return new OrderPaymentBO.Builder()
                .withId(entity.getId())
                .withPaymentType(entity.getPaymentType())
                .withStatus(entity.getStatus())
                .withReversedAt(entity.getReversedAt())
                .withWaiverAt(entity.getWaiverAt())
                .withPaidAt(entity.getPaidAt())
                .withPoiPayment(entity.getPoiPayment() != null ? PgPoiPaymentMapper.toDomain(entity.getPoiPayment()) : null)
                .build();
    }
}