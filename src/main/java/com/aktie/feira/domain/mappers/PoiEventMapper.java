package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.acquirer.PoiEventDTO;
import com.aktie.feira.domain.entities.PoiEventBO;

/**
 * @author WSpagnol
 */
public class PoiEventMapper {

    public static PoiEventDTO toDTO(PoiEventBO bo) {
        var dto = new PoiEventDTO();

        dto.setId(bo.getId());
        dto.setType(bo.getType());
        dto.setDescription(bo.getDescription());
        dto.setAddress(AddressMapper.toDTO(bo.getAddress()));
        dto.setDevice(PoiDeviceMapper.toDTO(bo.getDevice()));

        return dto;
    }

    public static PoiEventBO toBO(PoiEventDTO dto) {
        return new PoiEventBO.Builder()
                .withId(dto.getId())
                .withType(dto.getType())
                .withDescription(dto.getDescription())
                .withAddress(AddressMapper.toBO(dto.getAddress()))
                .withDevice(PoiDeviceMapper.toBO(dto.getDevice()))
                .build();
    }
}
