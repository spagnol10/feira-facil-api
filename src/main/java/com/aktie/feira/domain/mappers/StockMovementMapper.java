package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.StockMovementDTO;
import com.aktie.feira.domain.entities.StockMovementBO;

/**
 * @author WSpagnol
 */
public class StockMovementMapper {

    public static StockMovementDTO toDTO(StockMovementBO bo) {
        
        if (bo == null) {
            return null;
        }

        StockMovementDTO dto = new StockMovementDTO();

        dto.setId(bo.getId());
        dto.setType(bo.getType());
        dto.setCategory(bo.getCategory());
        dto.setProductId(bo.getProduct().getId().getValue().toString());
        dto.setProduct(ProductMapper.toDTO(bo.getProduct()));
        dto.setBalance(bo.getBalance());
        dto.setQuantity(bo.getQuantity());
        dto.setStock(StockMapper.toDTO(bo.getStock()));
        dto.setCreatedAt(bo.getCreatedAt());

        return dto;
    }

    public static StockMovementBO toBO(StockMovementDTO dto) {
        return new StockMovementBO.Builder()
                .withId(dto.getId())
                .withType(dto.getType())
                .withCategory(dto.getCategory())
                .withProduct(ProductMapper.toBO(dto.getProduct()))
                .withBalance(dto.getBalance())
                .withCreatedAt(dto.getCreatedAt())
                .withStock(StockMapper.toBO(dto.getStock()))
                .withQuantity(dto.getQuantity())
                .build();
    }

}
