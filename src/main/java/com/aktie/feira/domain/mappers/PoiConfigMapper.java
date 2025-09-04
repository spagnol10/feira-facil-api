package com.aktie.feira.domain.mappers;

import java.util.stream.Collectors;

import com.aktie.feira.domain.dtos.acquirer.PoiConfigDTO;
import com.aktie.feira.domain.entities.PoiConfigBO;

/**
 * @author WSpagnol
 */
public class PoiConfigMapper {

    public static PoiConfigDTO toDTO(PoiConfigBO bo) {
        if (bo == null) {
            return null;
        }

        var dto = new PoiConfigDTO();

        var poiDevice = bo.getDevices()
                .stream()
                .map(PoiDeviceMapper::toDTO)
                .collect(Collectors.toList());

        var poiEvents = bo.getEvents()
                .stream()
                .map(PoiEventMapper::toDTO)
                .collect(Collectors.toList());

        dto.setId(bo.getId());
        dto.setDevices(poiDevice);
        dto.setEvents(poiEvents);

        return dto;
    }

    public static PoiConfigBO toBO(PoiConfigDTO dto) {
        if (dto == null) {
            return null;
        }

        var poiDevice = dto.getDevices()
                .stream()
                .map(PoiDeviceMapper::toBO)
                .collect(Collectors.toList());

        var poiEvents = dto.getEvents()
                .stream()
                .map(PoiEventMapper::toBO)
                .collect(Collectors.toList());

        return new PoiConfigBO.Builder()
                .withId(dto.getId())
                .withDevices(poiDevice)
                .withEvents(poiEvents)
                .build();
    }
}
