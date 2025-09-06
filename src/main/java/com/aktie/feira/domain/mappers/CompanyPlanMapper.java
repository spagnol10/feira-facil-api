package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.company.CompanyPlanDTO;
import com.aktie.feira.domain.entities.CompanyPlanBO;
import com.aktie.feira.domain.enums.EnumExpirationTime;
import com.aktie.feira.domain.enums.EnumPlanStatus;
import com.aktie.feira.domain.enums.EnumPlanType;
import com.aktie.feira.domain.vo.CreatedAtVO;

public class CompanyPlanMapper {

    public static CompanyPlanDTO toDTO(CompanyPlanBO bo) {
        CompanyPlanDTO dto = new CompanyPlanDTO();

        dto.setId(bo.getId());
        dto.setName(bo.getName());
        dto.setDescription(bo.getDescription());
        dto.setType(bo.getType().getKey());
        dto.setStatus(bo.getStatus().getKey());
        dto.setPercentage(bo.getPercentage());
        dto.setExpirationTime(bo.getExpirationTime().getKey());
        dto.setCreatedAt(bo.getCreatedAt().getValue());

        return dto;
    }

    public static CompanyPlanBO toBO(CompanyPlanDTO dto) {
        if (dto == null) {
            return null;
        }

        return CompanyPlanBO.builder()
                .withId(dto.getId())
                .withName(dto.getName())
                .withDescription(dto.getDescription())
                .withType(EnumPlanType.parseByKey(dto.getType()))
                .withStatus(EnumPlanStatus.parseByKey(dto.getStatus()))
                .withPercentage(dto.getPercentage())
                .withExpirationTime(EnumExpirationTime.parseByKey(dto.getExpirationTime()))
                .withCreatedAt(new CreatedAtVO(dto.getCreatedAt()))
                .build();
    }

}