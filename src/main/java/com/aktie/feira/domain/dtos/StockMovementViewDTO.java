package com.aktie.feira.domain.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record StockMovementViewDTO(
        Integer movementId,
        String movementType,
        BigDecimal movementQuantity,
        BigDecimal movementBalance,
        LocalDateTime movementDate,
        String productName,
        Integer stockId,
        String companyName,
        UUID orderId,
        String orderStatus,
        BigDecimal orderDiscount,
        BigDecimal orderIncrease,
        String acquirerTransactionId,
        UUID userId,
        String customerName,
        String customerEmail
) {}
