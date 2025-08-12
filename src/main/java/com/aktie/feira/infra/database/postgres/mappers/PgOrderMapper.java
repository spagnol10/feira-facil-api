package com.aktie.feira.infra.database.postgres.mappers;

import java.util.List;
import java.util.stream.Collectors;

import com.aktie.feira.domain.entities.OrderBO;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.database.postgres.model.PgOrder;
import com.aktie.feira.infra.database.postgres.model.PgOrderItem;

/**
 * @author WSpagnol
 */
public class PgOrderMapper {

    public static PgOrder toEntity(OrderBO bo) {
        var panache = new PgOrder();

        List<PgOrderItem> items = bo.getItems() != null
                ? bo.getItems().stream()
                .map(PgOrderItemMapper::toEntity)
                .peek(item -> item.setOrder(panache))
                .collect(Collectors.toList())
                : null;

        panache.setId(bo.getId().getValue());
        panache.setCustomer(PgUserMapper.toEntity(bo.getCustomer()));
        panache.setIncrease(bo.getIncrease());
        panache.setDiscount(bo.getDiscount());
//        panache.setDate(LocalDate.now());
        panache.setItems(items);
        panache.setStatus(bo.getStatus());
        panache.setCompany(PgCompanyMapper.toEntity(bo.getCompany()));
//        panache.setSalePeriod(PgSalePeriodMapper.toEntity(bo.getSalePeriod()));
       panache.setOrderPayment(PgOrderPaymentMapper.toEntity(bo.getPayment()));
        panache.setAcquirerTransactionId(bo.getAcquirerId());

        return panache;
    }

    public static OrderBO toDomain(PgOrder entity) {
        var items = entity.getItems() != null
                ? entity.getItems().stream()
                .map(PgOrderItemMapper::toDomain)
                .collect(Collectors.toList())
                : null;

        return new OrderBO.Builder()
                .withId(new UuidVO(entity.getId().toString()))
                .withCustomer(PgUserMapper.toDomain(entity.getCustomer()))
                .withItems(items)
                .withIncrease(entity.getIncrease())
                .withDiscount(entity.getDiscount())
//                .withDate(entity.getDate())
                .withStatus(entity.getStatus())
                .withCompany(PgCompanyMapper.toDomain(entity.getCompany()))
//                .withSalePeriod(PgSalePeriodMapper.toDomain(entity.getSalePeriod()))
               .withPayment(PgOrderPaymentMapper.toDomain(entity.getOrderPayment()))
                .withAcquirerId(entity.getAcquirerTransactionId())
                .build();
    }
}