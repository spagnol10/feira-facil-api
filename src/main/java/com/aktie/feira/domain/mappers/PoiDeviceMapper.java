package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.acquirer.PoiDeviceDTO;
import com.aktie.feira.domain.entities.PoiDeviceBO;

/**
 * @author WSpagnol
 */
public class PoiDeviceMapper {
    public static PoiDeviceDTO toDTO(PoiDeviceBO bo) {
        var dto = new PoiDeviceDTO();

        dto.setId(bo.getId());
        dto.setSerialNumber(bo.getSerialNumber());
        dto.setDescription(bo.getDescription());
        dto.setStatus(bo.getStatus());
        dto.setCreatedAt(bo.getCreatedAt());

        return dto;
    }

    public static PoiDeviceBO toBO(PoiDeviceDTO dto) {
        return new PoiDeviceBO.Builder()
                .withId(dto.getId())
                .withSerialNumber(dto.getSerialNumber())
                .withDescription(dto.getDescription())
                .withStatus(dto.getStatus())
                .withCreatedAt(dto.getCreatedAt())
                .build();
    }

}
