package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.order.OrderDTO;
import com.aktie.feira.domain.dtos.order.OrderItemDTO;
import com.aktie.feira.domain.entities.OrderBO;
import com.aktie.feira.domain.vo.UuidVO;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author WSpagnol
 */
public class OrderMapper {

    public static OrderDTO toDTO(OrderBO bo) {
        OrderDTO dto = new OrderDTO();
        List<OrderItemDTO> items = null;

        if (bo.getItems() != null) {
            items = bo.getItems().stream()
                    .map(OrderItemMapper::toDTO)
                    .collect(Collectors.toList());
        }

        dto.setId(bo.getId().getValue().toString());
        dto.setCustomer(UserMapper.toDTO(bo.getCustomer()));
        dto.setDiscount(bo.getDiscount());
        dto.setIncrease(bo.getIncrease());
        dto.setItems(items);
        dto.setStatus(bo.getStatus());
        // dto.setCreatedAt(bo.getCreatedAt());
        // dto.setUpdatedAt(bo.getUpdatedAt());
        dto.setCompany(CompanyMapper.toDTO(bo.getCompany()));
        // dto.setSalePeriod(SalesPeriodMapper.toDTO(bo.getSalePeriod()));
        dto.setPayment(OrderPaymentMapper.toDTO(bo.getPayment()));
        dto.setAcquirerTrxId(bo.getAcquirerId());

        return dto;
    }

    public static OrderBO toBO(OrderDTO dto) {
        var items = dto.getItems() != null
                ? dto.getItems().stream().map(OrderItemMapper::toBO).collect(Collectors.toList())
                : null;

        return new OrderBO.Builder()
                .withId(new UuidVO(dto.getId()))
                .withCustomer(UserMapper.toBO(dto.getCustomer()))
                .withDiscount(dto.getDiscount())
                .withIncrease(dto.getIncrease())
                .withItems(items)
                .withStatus(dto.getStatus())
                // .withCreatedAt(dto.getCreatedAt())
                // .withUpdatedAt(dto.getUpdatedAt())
                .withCompany(CompanyMapper.toBO(dto.getCompany()))
                // .withSalePeriod(SalesPeriodMapper.toBO(dto.getSalePeriod()))
                .withPayment(OrderPaymentMapper.toBO(dto.getPayment()))
                .withAcquirerId(dto.getAcquirerTrxId())
                .build();
    }
}