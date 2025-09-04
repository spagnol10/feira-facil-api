package com.aktie.feira.presenters.mappers;

import com.aktie.feira.domain.dtos.stock.StockMovementDTO;
import com.aktie.feira.domain.mappers.CompanyMapper;
import com.aktie.feira.presenters.dtos.response.ProductLightDTO;
import com.aktie.feira.presenters.dtos.response.StockMovementResponseDTO;

public class StockMovementResMapper {

    public static StockMovementResponseDTO toRestDTO(StockMovementDTO dto) {
        var product = dto.getProduct();

        ProductLightDTO productLight = new ProductLightDTO();
        productLight.setId(dto.getProductId());
        productLight.setName(dto.getProduct().getName());
        productLight.setImageUrl(dto.getProduct().getImageUrl());
        productLight.setStock(dto.getProduct().getStock());

        return new StockMovementResponseDTO(
                dto.getId(),
                dto.getType(),
                productLight,
                dto.getBalance(),
                dto.getQuantity(),
                dto.getCreatedAt());
    }

}
