package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.PoiEventBO;
import com.aktie.feira.infra.database.postgres.model.PgPoiEvent;

/**
 * @author WSpagnol
 */
public class PgPoiEventMapper {

    public static PgPoiEvent toEntity(PoiEventBO bo) {
        var panache = new PgPoiEvent();

        panache.setId(bo.getId());
        panache.setType(bo.getType());
        panache.setDescription(bo.getDescription());
        panache.setAddress(PgAddressMapper.toEntity(bo.getAddress()));
        panache.setDevice(PgPoiDeviceMapper.toEntity(bo.getDevice()));

        return panache;
    }

    public static PoiEventBO toDomain(PgPoiEvent entity) {
        return new PoiEventBO.Builder()
                .withId(entity.getId())
                .withType(entity.getType())
                .withDescription(entity.getDescription())
                .withAddress(PgAddressMapper.toDomain(entity.getAddress()))
                .withDevice(PgPoiDeviceMapper.toDomain(entity.getDevice()))
                .build();
    }
}
