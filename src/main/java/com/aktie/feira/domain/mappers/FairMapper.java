package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.fair.FairDTO;
import com.aktie.feira.domain.entities.FairBO;
import com.aktie.feira.domain.enums.EnumWeekDay;
import com.aktie.feira.domain.vo.CreatedAtVO;
import com.aktie.feira.domain.vo.UuidVO;

/**
 * @author WSpagnol
 */
public class FairMapper {

    public static FairDTO toDTO(FairBO bo) {
        FairDTO dto = new FairDTO();
        var weekDays = bo.getDaysOfWeek().stream()
                .map(item -> item.getKey()).toList();

        dto.setId(bo.getId().getValue().toString());
        dto.setName(bo.getName());
        dto.setAddress(AddressMapper.toDTO(bo.getAddress()));
        dto.setDescription(bo.getDescription());
        dto.setDaysOfWeek(weekDays);
        dto.setActive(bo.isActive());
        dto.setValidationPerformed(bo.isValidationPerformed());
        dto.setCreatedAt(bo.getCreateAt() != null ? bo.getCreateAt().getValue() : null);
        dto.setUpdatedAt(bo.getUpdateAt());
        dto.setStartAt(bo.getStartAt());
        dto.setEndAt(bo.getEndAt());

        return dto;
    }

    public static FairBO toBO(FairDTO dto) {
        var weekDays = dto.getDaysOfWeek().stream()
                .map(item -> EnumWeekDay.parseByKey(item))
                .toList();

        return new FairBO.Builder()
                .withId(new UuidVO(dto.getId()))
                .withName(dto.getName())
                .withAddress(AddressMapper.toBO(dto.getAddress()))
                .withDescription(dto.getDescription())
                .withDaysOfWeek(weekDays)
                .withActiveStatus(dto.isActive())
                .withValidationPerformed(dto.isValidationPerformed())
                .withCreatedAt(new CreatedAtVO(dto.getCreatedAt()))
                .withUpdatedAt(dto.getUpdatedAt())
                .withDisabledAt(dto.getDisabledAt())
                .withStartAt(dto.getStartAt())
                .withEndAt(dto.getEndAt())
                .build();
    }
}
