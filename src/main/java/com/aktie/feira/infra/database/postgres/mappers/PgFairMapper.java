package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.FairBO;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.database.postgres.model.PgFair;

/**
 * @author WSpagnol
 */
public class PgFairMapper {

    public static PgFair toEntity(FairBO bo) {
        var entity = new PgFair();

        entity.setId(bo.getId().getValue());
        entity.setName(bo.getName());
        entity.setAddress(PgAddressMapper.toEntity(bo.getAddress()));
        entity.setDescription(bo.getDescription());
        entity.setDaysOfWeek(bo.getDaysOfWeek());
        entity.setActive(bo.isActive());
        entity.setValidationPerformed(bo.isValidationPerformed());
        entity.setDisabledAt(bo.getDisabledAt());
        entity.setStartAt(bo.getStartAt());
        entity.setEndAt(bo.getEndAt());

        return entity;
    }

    public static FairBO toDomain(PgFair entity) {

        return new FairBO.Builder()
                .withId(new UuidVO(entity.getId().toString()))
                .withName(entity.getName())
                .withAddress(PgAddressMapper.toDomain(entity.getAddress()))
                .withDescription(entity.getDescription())
                .withDaysOfWeek(entity.getDaysOfWeek())
                .withActiveStatus(entity.isActive())
                .withValidationPerformed(entity.isValidationPerformed())
                .withDisabledAt(entity.getDisabledAt())
                .withStartAt(entity.getStartAt())
                .withEndAt(entity.getEndAt())
                .build();
    }
}
