package com.aktie.feira.presenters.mappers;

import com.aktie.feira.domain.dtos.product.ProductDTO;
import com.aktie.feira.presenters.dtos.response.ProductResDTO;

public class ProductResMapper {

    public static ProductResDTO toRestDTO(ProductDTO dto) {
        return new ProductResDTO(
                dto.getId(),
                dto.getCode(),
                dto.getName(),
                dto.getImageUrl(),
                dto.getDescription(),
                dto.getCostPrice(),
                dto.getSellingPrice(),
                dto.getStock(),
                dto.getMeasurementType(),
                dto.getMeasurementUnit(),
                dto.getCategory(),
                dto.isActive());
    }

}
