package com.aktie.feira.infra.database.postgres.mappers;

import java.util.List;
import java.util.stream.Collectors;

import com.aktie.feira.domain.entities.AddressBO;
import com.aktie.feira.domain.entities.CompanyBO;
import com.aktie.feira.domain.entities.UserBO;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.database.postgres.model.PgAddress;
import com.aktie.feira.infra.database.postgres.model.PgCompany;
import com.aktie.feira.infra.database.postgres.model.PgUser;

/**
 * @author WSpagnol
 */
public class PgUserMapper {

    public static PgUser toEntity(UserBO bo) {

        if (bo == null) {
            return null;
        }

        PgAddress address = null;
        List<PgCompany> companies = null;

        if (bo.getAddress() != null) {
            address = PgAddressMapper.toEntity(bo.getAddress());
        }

        if (ListUtil.isNotNullOrEmpty(bo.getCompanies())) {
            companies = bo.getCompanies().stream()
                .map(PgCompanyMapper::toEntity)
                .collect(Collectors.toList());
        }

        var entity = new PgUser();
        entity.setId(bo.getId().getValue());
        entity.setName(bo.getName());
        entity.setEmail(bo.getEmail());
        entity.setDocument(bo.getDocument());
        entity.setGender(bo.getGender());
        entity.setRole(bo.getRole());
        entity.setPassword(bo.getPassword());
        entity.setPhone(bo.getPhone());
        entity.setBirthdate(bo.getBirthdate());
        entity.setAddress(address);
        entity.setCompanies(companies);

        return entity;
    }

    public static UserBO toDomain(PgUser entity) {
        if (entity == null) {
            return null;
        }

        AddressBO address = null;
        List<CompanyBO> companies = null;

        if (entity.getAddress() != null) {
            address = PgAddressMapper.toDomain(entity.getAddress());
        }

        if (ListUtil.isNotNullOrEmpty(entity.getCompanies())) {
            companies = entity.getCompanies().stream()
                .map(PgCompanyMapper::toDomain)
                .collect(Collectors.toList());
        }

        return new UserBO.Builder()
                .withId(new UuidVO(entity.getId().toString()))
                .withName(entity.getName())
                .withEmail(entity.getEmail())
                .withDocument(entity.getDocument())
                .withGender(entity.getGender())
                .withRole(entity.getRole())
                .withPassword(entity.getPassword())
                .withPhoneNumber(entity.getPhone())
                .withAddress(address)
                .withDateOfBirth(entity.getBirthdate())
                .withCompanies(companies)
                .build();
    }
}
