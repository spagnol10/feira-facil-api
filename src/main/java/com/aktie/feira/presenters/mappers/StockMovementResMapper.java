package com.aktie.feira.presenters.mappers;

import com.aktie.feira.domain.dtos.stock.StockMovementDTO;
import com.aktie.feira.presenters.dtos.response.ProductLightDTO;
import com.aktie.feira.presenters.dtos.response.StockMovementResponseDTO;

import java.time.format.DateTimeFormatter;

public class StockMovementResMapper {

    public static StockMovementResponseDTO toRestDTO(StockMovementDTO dto) {
        ProductLightDTO productLight = new ProductLightDTO();
        productLight.setId(dto.getProductId());
        productLight.setName(dto.getProduct().getName());
        productLight.setImageUrl(dto.getProduct().getImageUrl());
        productLight.setSellingPrice(dto.getProduct().getSellingPrice());
        productLight.setCostPrice(dto.getProduct().getCostPrice());
        productLight.setStock(dto.getProduct().getStock());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        var createdAt = dto.getCreatedAt().format(formatter);

        return new StockMovementResponseDTO(
                dto.getId(),
                dto.getType(),
                productLight,
                dto.getBalance(),
                dto.getQuantity(),
                createdAt);
    }

}
