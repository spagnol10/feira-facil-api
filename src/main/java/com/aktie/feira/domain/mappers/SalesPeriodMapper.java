package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.sales.SalePeriodDTO;
import com.aktie.feira.domain.entities.SalePeriodBO;

/**
 * @author WSpagnol
 */
public class SalesPeriodMapper {

    public static SalePeriodDTO toDTO(SalePeriodBO bo) {
        SalePeriodDTO dto = new SalePeriodDTO();

        dto.setId(bo.getId());
        dto.setCompany(CompanyMapper.toDTO(bo.getCompany()));
        dto.setFair(FairMapper.toDTO(bo.getFair()));
        dto.setStartAt(bo.getStartAt());
        dto.setEndAt(bo.getEndAt());

    return dto;
    }


    public static SalePeriodBO toBO(SalePeriodDTO dto) {

        return new SalePeriodBO.Builder()
                .withId(dto.getId())
                .withCompany(CompanyMapper.toBO(dto.getCompany()))
                .withFair(FairMapper.toBO(dto.getFair()))
                .withStartAt(dto.getStartAt())
                .withEndAt(dto.getEndAt())
                .build();
    }

}
