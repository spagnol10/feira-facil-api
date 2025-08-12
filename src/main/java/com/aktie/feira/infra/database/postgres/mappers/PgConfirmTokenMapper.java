package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.TokenBO;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.database.postgres.model.PgConfirmToken;

public class PgConfirmTokenMapper {

    public static PgConfirmToken toEntity(TokenBO bo) {
        PgConfirmToken entity = new PgConfirmToken();

        entity.setId(bo.getId().getValue());
        entity.setToken(bo.getToken());
        entity.setEmail(bo.getEmail());
        entity.setCodeType(bo.getCodeType());
        entity.setExternalId(bo.getExternalId());
        entity.setExpiryDate(bo.getExpiryDate());

        return entity;
    }

    public static TokenBO toDomain(PgConfirmToken entity) {
        if (entity == null) {
            return null;
        }

        return new TokenBO.Builder()
                .withId(new UuidVO(entity.getId().toString()))
                .withToken(entity.getToken())
                .withEmail(entity.getEmail())
                .withExpiryDate(entity.getExpiryDate())
                .withCodeType(entity.getCodeType())
                .withExternalId(entity.getExternalId())
                .build();
    }
}
