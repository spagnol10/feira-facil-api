package com.aktie.feira.presenters.dtos.response;

import com.aktie.feira.domain.enums.EnumOrderStatus;

public record OrderResDTO(String id, EnumOrderStatus status) {
}