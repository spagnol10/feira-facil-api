package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.CompanyOwnerBO;
import com.aktie.feira.domain.vo.CreatedAtVO;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.database.postgres.model.PgCompanyOwner;

/**
 * @author WSpagnol
 */
public class PgCompanyOwnerMapper {

    public static PgCompanyOwner toEntity(CompanyOwnerBO bo) {
        if (bo == null) {
            return null;
        }

        var panache = new PgCompanyOwner();

        panache.setId(bo.getId().getValue());
        panache.setName(bo.getName());
        panache.setEmail(bo.getEmail());
        panache.setDocument(bo.getDocument());
        panache.setPhone(bo.getPhone());
        panache.setBirthdate(bo.getBirthdate());
        panache.setMonthlyIncome(bo.getMonthlyIncome());
        panache.setOccupation(bo.getOccupation());
        panache.setAddress(PgAddressMapper.toEntity(bo.getAddress()));
        panache.setCreatedAt(bo.getCreatedAt().getValue());
        panache.setUpdatedAt(bo.getUpdatedAt());
        panache.setDisabledAt(bo.getDisabledAt());

        return panache;
    }

    public static CompanyOwnerBO toDomain(PgCompanyOwner entity) {
        if (entity == null) {
            return null;
        }

        return new CompanyOwnerBO.Builder()
                .withId(new UuidVO(entity.getId().toString()))
                .withCreatedAt(new CreatedAtVO(entity.getCreatedAt()))
                .withUpdatedAt(entity.getUpdatedAt())
                .withPhone(entity.getPhone())
                .withDisabledAt(entity.getDisabledAt())
                .withAddress(PgAddressMapper.toDomain(entity.getAddress()))
                .withMonthlyIncome(entity.getMonthlyIncome())
                .withOccupation(entity.getOccupation())
                .withName(entity.getName())
                .withEmail(entity.getEmail())
                .withDocument(entity.getDocument())
                .withBirthdate(entity.getBirthdate())   
                .build();
    }

}
