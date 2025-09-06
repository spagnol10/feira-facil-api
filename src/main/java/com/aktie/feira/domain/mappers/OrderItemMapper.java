package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.order.OrderItemDTO;
import com.aktie.feira.domain.entities.OrderItemBO;
import com.aktie.feira.domain.vo.UuidVO;

/**
 * @author WSpagnol
 */
public class OrderItemMapper {

    public static OrderItemDTO toDTO(OrderItemBO bo) {
        OrderItemDTO dto = new OrderItemDTO();

        dto.setId(bo.getId().toString());
        dto.setQuantity(bo.getQuantity());
        dto.setSalePrice(bo.getSalePrice());
        dto.setProduct(ProductMapper.toDTO(bo.getProduct()));

        return dto;
    }

    public static OrderItemBO toBO(OrderItemDTO dto) {
        return new OrderItemBO.Builder()
                .withId(new UuidVO(dto.getId()))
                .withQuantity(dto.getQuantity())
                .withSalesPrice(dto.getSalePrice())
                .withProduct(ProductMapper.toBO(dto.getProduct()))
                .build();
    }
}