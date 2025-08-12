package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.ProductBO;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.database.postgres.model.PgProduct;

/**
 * @author WSpagnol
 */
public class PgProductMapper {

    public static PgProduct toEntity(ProductBO bo) {
        var panache = new PgProduct();

        panache.setId(bo.getId().getValue());
        panache.setCode(bo.getCode());
        panache.setName(bo.getName());
        panache.setDescription(bo.getDescription());
        panache.setSellingPrice(bo.getSellingPrice());
        panache.setCostPrice(bo.getCostPrice());
        panache.setCompany(PgCompanyMapper.toEntity(bo.getCompany()));
        panache.setCategory(bo.getCategory());
        panache.setMeasurementType(bo.getMeasurementType());
        panache.setMeasurementUnit(bo.getMeasurementUnit());
        panache.setImageUrl(bo.getImageUrl());
        panache.setDisabledAt(bo.getDisabledAt());
        panache.setActive(bo.getActive());
        panache.setStock(bo.getStock());

        return panache;
    }

    public static ProductBO toDomain(PgProduct entity) {
        return new ProductBO.Builder()
                .withId(new UuidVO(entity.getId().toString()))
                .withCode(entity.getCode())
                .withName(entity.getName())
                .withDescription(entity.getDescription())
                .withSellingPrice(entity.getSellingPrice())
                .withCostPrice(entity.getCostPrice())
                .withCategory(entity.getCategory())
                .withCompany(PgCompanyMapper.toDomain(entity.getCompany()))
                .withMeasurementType(entity.getMeasurementType())
                .withMeasurementUnit(entity.getMeasurementUnit())
                .withImageUrl(entity.getImageUrl())
                .withDisabledAt(entity.getDisabledAt())
                .withActive(entity.isActive())
                .withStock(entity.getStock())
                .build();
    }
}