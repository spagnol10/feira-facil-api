package com.aktie.feira.presenters.dtos;

import com.aktie.feira.domain.enums.EnumOrderStatus;

public record OrderResDTO(String id, EnumOrderStatus status) {
}