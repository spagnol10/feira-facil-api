package com.aktie.feira.infra.database.postgres.mappers;

import java.util.stream.Collectors;

import com.aktie.feira.domain.entities.PoiConfigBO;
import com.aktie.feira.infra.database.postgres.model.PgPoiConfig;

/**
 * @author WSpagnol
 */
public class PgPoiConfigMapper {

    public static PgPoiConfig toEntity(PoiConfigBO bo) {
        if (bo == null) {
            return null;
        }

        var poiDevice = bo.getDevices()
                .stream()
                .map(PgPoiDeviceMapper::toEntity)
                .collect(Collectors.toList());

        var poiEvents = bo.getEvents()
                .stream()
                .map(PgPoiEventMapper::toEntity)
                .collect(Collectors.toList());

        var panache = new PgPoiConfig();

        panache.setId(bo.getId());
        panache.setDevices(poiDevice);
        panache.setEvents(poiEvents);

        return panache;
    }

    public static PoiConfigBO toDomain(PgPoiConfig entity) {
        if (entity == null) {
            return null;
        }

        var poiDevice = entity.getDevices()
                .stream()
                .map(PgPoiDeviceMapper::toDomain)
                .collect(Collectors.toList());

        var poiEvents = entity.getEvents()
                .stream()
                .map(PgPoiEventMapper::toDomain)
                .collect(Collectors.toList());

        return new PoiConfigBO.Builder()
                .withId(entity.getId())
                .withDevices(poiDevice)
                .withEvents(poiEvents)
                .build();
    }
}
