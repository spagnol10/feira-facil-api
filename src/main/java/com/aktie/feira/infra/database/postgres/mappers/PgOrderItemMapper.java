package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.OrderItemBO;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.database.postgres.model.PgOrderItem;

/**
 * @author WSpagnol
 */
public class PgOrderItemMapper {

    public static PgOrderItem toEntity(OrderItemBO bo) {
        var panache = new PgOrderItem();

        panache.setId(bo.getId().getValue());
        panache.setQuantity(bo.getQuantity());
        panache.setSalePrice(bo.getSalePrice());
        panache.setProduct(PgProductMapper.toEntity(bo.getProduct()));

        return panache;
    }

    public static OrderItemBO toDomain(PgOrderItem entity) {
        return new OrderItemBO.Builder()
                .withId(new UuidVO(entity.getId().toString()))
                .withQuantity(entity.getQuantity())
                .withSalesPrice(entity.getSalePrice())
                .withProduct(PgProductMapper.toDomain(entity.getProduct()))
                .build();
    }
}