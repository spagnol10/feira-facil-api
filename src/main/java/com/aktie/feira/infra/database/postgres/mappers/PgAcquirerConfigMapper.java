package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.AcquirerConfigBO;
import com.aktie.feira.domain.entities.CompanyBO;
import com.aktie.feira.infra.database.postgres.model.PgAcquirerConfig;
import com.aktie.feira.infra.database.postgres.model.PgCompany;

/**
 * @author WSpagnol
 */
public class PgAcquirerConfigMapper {

    public static PgAcquirerConfig toEntity(AcquirerConfigBO bo, PgCompany company) {
        if (bo == null) {
            return null;
        }

        var panache = new PgAcquirerConfig();

        panache.setId(bo.getId());
        panache.setAcquirerId(bo.getAcquirerId());
        panache.setStatus(bo.getStatus());
        panache.setBankAccount(PgBankAccountMapper.toEntity(bo.getBankAccount()));
        panache.setTransferConfig(PgTransferConfigMapper.toEntity(bo.getTransferConfig()));
        panache.setAnticipationConfig(PgAntecipationConfigMapper.toEntity(bo.getAnticipationConfig()));
        panache.setPoiConfig(PgPoiConfigMapper.toEntity(bo.getPoiConfig()));
        panache.setCompany(company);

        return panache;
    }

    public static AcquirerConfigBO toDomain(PgAcquirerConfig entity, CompanyBO company) {
        if (entity == null) {
            return null;
        }

        return new AcquirerConfigBO.Builder()
                .withId(entity.getId())
                .withAcquirerId(entity.getAcquirerId())
                .withStatus(entity.getStatus())
                .withBankAccount(PgBankAccountMapper.toDomain(entity.getBankAccount()))
                .withTransferConfig(PgTransferConfigMapper.toDomain(entity.getTransferConfig()))
                .withAnticipationConfig(PgAntecipationConfigMapper.toDomain(entity.getAnticipationConfig()))
                .withPoiConfig(PgPoiConfigMapper.toDomain(entity.getPoiConfig()))
                .withCompany(company)
                .build();
    }

        public static PgAcquirerConfig toEntity(AcquirerConfigBO bo) {
        if (bo == null) {
            return null;
        }

        var panache = new PgAcquirerConfig();

        panache.setId(bo.getId());
        panache.setAcquirerId(bo.getAcquirerId());
        panache.setStatus(bo.getStatus());
        panache.setBankAccount(PgBankAccountMapper.toEntity(bo.getBankAccount()));
        panache.setTransferConfig(PgTransferConfigMapper.toEntity(bo.getTransferConfig()));
        panache.setAnticipationConfig(PgAntecipationConfigMapper.toEntity(bo.getAnticipationConfig()));
        panache.setPoiConfig(PgPoiConfigMapper.toEntity(bo.getPoiConfig()));
        panache.setCompany(PgCompanyMapper.toEntity(bo.getCompany()));

        return panache;
    }

    public static AcquirerConfigBO toDomain(PgAcquirerConfig entity) {
        if (entity == null) {
            return null;
        }

        return new AcquirerConfigBO.Builder()
                .withId(entity.getId())
                .withAcquirerId(entity.getAcquirerId())
                .withStatus(entity.getStatus())
                .withBankAccount(PgBankAccountMapper.toDomain(entity.getBankAccount()))
                .withTransferConfig(PgTransferConfigMapper.toDomain(entity.getTransferConfig()))
                .withAnticipationConfig(PgAntecipationConfigMapper.toDomain(entity.getAnticipationConfig()))
                .withPoiConfig(PgPoiConfigMapper.toDomain(entity.getPoiConfig()))
                .withCompany(PgCompanyMapper.toDomain(entity.getCompany()))
                .build();
    }
    
}
