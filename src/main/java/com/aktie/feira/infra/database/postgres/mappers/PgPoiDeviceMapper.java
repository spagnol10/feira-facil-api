package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.PoiDeviceBO;
import com.aktie.feira.infra.database.postgres.model.PgPoiDevice;

/**
 * @author WSpagnol
 */
public class PgPoiDeviceMapper {

    public static PgPoiDevice toEntity(PoiDeviceBO bo) {
        var panache = new PgPoiDevice();

//        panache.setId(bo.getId());
        panache.setSerialNumber(bo.getSerialNumber());
        panache.setDescription(bo.getDescription());
        panache.setStatus(bo.getStatus());

        return panache;
    }

    public static PoiDeviceBO toDomain(PgPoiDevice entity) {
        return new PoiDeviceBO.Builder()
                .withId(entity.getId())
                .withSerialNumber(entity.getSerialNumber())
                .withDescription(entity.getDescription())
                .withStatus(entity.getStatus())
                .build();

    }

}
