package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.AddressBO;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.database.postgres.model.PgAddress;

/**
 * @author WSpagnol
 */
public class PgAddressMapper {

    public static PgAddress toEntity(AddressBO bo) {
        if (bo == null) {
            return null;
        }

        var panache = new PgAddress();

        panache.setId(bo.getId().getValue());
        panache.setZipCode(bo.getZipCode());
        panache.setStreet(bo.getStreet());
        panache.setNumber(bo.getNumber());
        panache.setComplement(bo.getComplement());
        panache.setNeighborhood(bo.getNeighborhood());
        panache.setCity(bo.getCity());
        panache.setState(bo.getState());
        panache.setCountry(bo.getCountry());

        return panache;
    }

    public static AddressBO toDomain(PgAddress entity) {
        if (entity == null) {
            return null;
        }

        return new AddressBO.Builder()
                .withId(new UuidVO(entity.getId().toString()))
                .withZipCode(entity.getZipCode())
                .withStreet(entity.getStreet())
                .withNumber(entity.getNumber())
                .withComplement(entity.getComplement())
                .withNeighborhood(entity.getNeighborhood())
                .withCity(entity.getCity())
                .withState(entity.getState())
                .withCountry(entity.getCountry())
                .build();
    }

}
