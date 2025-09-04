package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.company.CompanyOwnerDTO;
import com.aktie.feira.domain.entities.CompanyOwnerBO;
import com.aktie.feira.domain.vo.CreatedAtVO;
import com.aktie.feira.domain.vo.UuidVO;

/**
 * @author WSpagnol
 */
public class CompanyOwnerMapper {

    public static CompanyOwnerDTO toDTO(CompanyOwnerBO bo) {
        if (bo == null) {
            return null;
        }

        var dto = new CompanyOwnerDTO();
        
        dto.setId(bo.getId().getValue().toString());
        dto.setName(bo.getName());
        dto.setEmail(bo.getEmail());
        dto.setPhone(bo.getPhone());
        dto.setDocument(bo.getDocument());
        dto.setBirthdate(bo.getBirthdate());
        dto.setMonthlyIncome(bo.getMonthlyIncome());
        dto.setOccupation(bo.getOccupation());
        dto.setAddress(AddressMapper.toDTO(bo.getAddress()));
        dto.setCreatedAt(bo.getCreatedAt().getValue());
        dto.setUpdatedAt(bo.getUpdatedAt());
        dto.setDisabledAt(bo.getDisabledAt());

        return dto;
    }

    public static CompanyOwnerBO toBO(CompanyOwnerDTO dto) {
        if (dto == null) {
            return null;
        }

        return new CompanyOwnerBO.Builder()
                .withId(new UuidVO(dto.getId()))
                .withCreatedAt(new CreatedAtVO(dto.getCreatedAt()))
                .withUpdatedAt(dto.getUpdatedAt())
                .withDisabledAt(dto.getDisabledAt())
                .withAddress(AddressMapper.toBO(dto.getAddress()))
                .withMonthlyIncome(dto.getMonthlyIncome())
                .withOccupation(dto.getOccupation())
                .withName(dto.getName())
                .withPhone(dto.getPhone())
                .withEmail(dto.getEmail())
                .withDocument(dto.getDocument())
                .withBirthdate(dto.getBirthdate())   
                .build();
    }

}
