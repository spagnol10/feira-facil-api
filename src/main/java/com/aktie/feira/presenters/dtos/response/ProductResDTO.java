package com.aktie.feira.presenters.dtos.response;

import java.math.BigDecimal;

import com.aktie.feira.domain.enums.EnumMeasurementType;
import com.aktie.feira.domain.enums.EnumMeasurementUnit;
import com.aktie.feira.domain.enums.EnumProductCategory;

public record ProductResDTO(
        String id,
        String code,
        String name,
        String imageUrl,
        String description,
        BigDecimal costPrice,
        BigDecimal sellingPrice,
        BigDecimal stock,
        EnumMeasurementType measurementType,
        EnumMeasurementUnit measurementUnit,
        EnumProductCategory category,
        boolean active) {
}