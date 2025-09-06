package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.user.AddressDTO;
import com.aktie.feira.domain.entities.AddressBO;
import com.aktie.feira.domain.vo.UuidVO;

/**
 * @author WSpagnol
 */
public class AddressMapper {

    public static AddressDTO toDTO(AddressBO bo) {
        
        if (bo == null) {
            return null;
        }
        
        AddressDTO dto = new AddressDTO();

        dto.setId(bo.getId().getValue().toString());
        dto.setStreet(bo.getStreet());
        dto.setNumber(bo.getNumber());
        dto.setComplement(bo.getComplement());
        dto.setNeighborhood(bo.getNeighborhood());
        dto.setCity(bo.getCity());
        dto.setState(bo.getState());
        dto.setCountry(bo.getCountry());
        dto.setZipCode(bo.getZipCode());
        dto.setCreatedAt(bo.getCreatedAt());
        dto.setUpdatedAt(bo.getUpdatedAt());

        return dto;
    }

    public static AddressBO toBO(AddressDTO dto) {
        if (dto == null){
            return null;
        }

        return new AddressBO.Builder()
                .withId(new UuidVO(dto.getId()))
                .withStreet(dto.getStreet())
                .withNumber(dto.getNumber())
                .withComplement(dto.getComplement())
                .withNeighborhood(dto.getNeighborhood())
                .withCity(dto.getCity())
                .withState(dto.getState())
                .withCountry(dto.getCountry())
                .withZipCode(dto.getZipCode())
                .withCreatedAt(dto.getCreatedAt())
                .withUpdatedAt(dto.getUpdatedAt())
                .build();
    }

}
