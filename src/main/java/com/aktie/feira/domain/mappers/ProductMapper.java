package com.aktie.feira.domain.mappers;

import java.math.BigDecimal;
import java.util.Base64;
import java.util.Objects;

import com.aktie.feira.domain.dtos.ProductDTO;
import com.aktie.feira.domain.entities.ProductBO;
import com.aktie.feira.domain.entities.StockMovementBO;
import com.aktie.feira.domain.vo.UuidVO;

/**
 * @author WSpagnol
 */
public class ProductMapper {

    public static ProductDTO toDTO(ProductBO bo) {
        if (bo == null) {
            return null;
        }

        ProductDTO dto = new ProductDTO();
        dto.setId(bo.getId().getValue().toString());
        dto.setCode(bo.getCode());
        dto.setName(bo.getName());
        dto.setDescription(bo.getDescription());
        dto.setSellingPrice(bo.getSellingPrice());
        dto.setCostPrice(bo.getCostPrice());
        dto.setCompany(CompanyMapper.toDTO(bo.getCompany()));
        dto.setMeasurementType(bo.getMeasurementType());
        dto.setMeasurementUnit(bo.getMeasurementUnit());
        dto.setCategory(bo.getCategory());
        dto.setImageUrl(bo.getImageUrl());
        dto.setStock(Objects.isNull(bo.getStock()) ? BigDecimal.ZERO : bo.getStock());
        dto.setActive(bo.getActive());

        return dto;
    }

    public static ProductBO toBO(ProductDTO dto) {
        if (dto == null) {
            return null;
        }

        return new ProductBO.Builder()
                .withId(new UuidVO(dto.getId()))
                .withCode(dto.getCode())
                .withName(dto.getName())
                .withDescription(dto.getDescription())
                .withSellingPrice(dto.getSellingPrice())
                .withCostPrice(dto.getCostPrice())
                .withStock(dto.getStock())
                .withCompany(CompanyMapper.toBO(dto.getCompany()))
                .withMeasurementType(dto.getMeasurementType())
                .withMeasurementUnit(dto.getMeasurementUnit())
                .withCategory(dto.getCategory())
                .withImageUrl(dto.getImageUrl())
                .withStock(dto.getStock())
                .withActive(dto.isActive())
                .build();

    }

    public static ProductDTO fromMovementToDTO(StockMovementBO movementBO) {

        if (movementBO == null) {
            return null;
        }

        var bo = movementBO.getProduct();

        ProductDTO dto = new ProductDTO();
        dto.setId(bo.getId().getValue().toString());
        dto.setCode(bo.getCode());
        dto.setName(bo.getName());
        dto.setDescription(bo.getDescription());
        dto.setSellingPrice(bo.getSellingPrice());
        dto.setCostPrice(bo.getCostPrice());
        dto.setCompany(CompanyMapper.toDTO(bo.getCompany()));
        dto.setMeasurementType(bo.getMeasurementType());
        dto.setMeasurementUnit(bo.getMeasurementUnit());
        dto.setCategory(bo.getCategory());
        dto.setImageUrl(bo.getImageUrl());
        dto.setStock(movementBO.getBalance());
        dto.setActive(bo.getActive());

        return dto;
    }
}
