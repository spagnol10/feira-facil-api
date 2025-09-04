package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.order.OrderPaymentDTO;
import com.aktie.feira.domain.entities.OrderPaymentBO;

/**
 * @author WSpagnol
 */
public class OrderPaymentMapper {

    public static OrderPaymentDTO toDTO(OrderPaymentBO bo) {
        var dto = new OrderPaymentDTO();

        dto.setId(bo.getId());
        dto.setPaymentType(bo.getPaymentType());
        dto.setStatus(bo.getStatus());
        dto.setCreatedAt(bo.getCreatedAt());
        dto.setReversedAt(bo.getReversedAt());
        dto.setWaiverAt(bo.getWaiverAt());
        dto.setPaidAt(bo.getPaidAt());
        dto.setInstalments(bo.getInstalments());

        if (bo.getPoiPayment() != null) {
            dto.setPoiPayment(PoiPaymentMapper.toDTO(bo.getPoiPayment()));
        }

        return dto;
    }

    public static OrderPaymentBO toBO(OrderPaymentDTO dto) {
        return new OrderPaymentBO.Builder()
                .withId(dto.getId())
                .withPaymentType(dto.getPaymentType())
                .withStatus(dto.getStatus())
                .withCreatedAt(dto.getCreatedAt())
                .withReversedAt(dto.getReversedAt())
                .withWaiverAt(dto.getWaiverAt())
                .withPaidAt(dto.getPaidAt())
                .withInstalments(dto.getInstalments())
                .withPoiPayment( PoiPaymentMapper.toBO(dto.getPoiPayment()))
                .build();
    }
}