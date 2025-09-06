package com.aktie.feira.presenters.dtos.response;

import com.aktie.feira.domain.dtos.product.ProductDTO;
import com.aktie.feira.domain.enums.EnumMovementType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record StockMovementResponseDTO (
        Integer id,
        EnumMovementType type,
        ProductLightDTO product,
        BigDecimal balance,
        BigDecimal quantity,
        LocalDateTime createdAt
){

}