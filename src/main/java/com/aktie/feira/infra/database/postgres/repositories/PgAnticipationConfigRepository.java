package com.aktie.feira.infra.database.postgres.repositories;

import com.aktie.feira.domain.entities.AnticipationConfigBO;
import com.aktie.feira.domain.repositories.IAnticipationConfig;
import com.aktie.feira.infra.database.postgres.mappers.PgAntecipationConfigMapper;
import com.aktie.feira.infra.database.postgres.model.PgAntecipationConfig;

import jakarta.enterprise.context.ApplicationScoped;

/**
 *
 * @author WSpagnol
 */
@ApplicationScoped
public class PgAnticipationConfigRepository implements IAnticipationConfig {
    @Override
    public AnticipationConfigBO mergeAntecipationConfig(AnticipationConfigBO bo) {
        var entity = PgAntecipationConfigMapper.toEntity(bo);

        PgAntecipationConfig.getEntityManager().merge(entity);

        return PgAntecipationConfigMapper.toDomain(entity);
    }

    @Override
    public AnticipationConfigBO createAntecipationConfig(AnticipationConfigBO bo) {
        var entity = PgAntecipationConfigMapper.toEntity(bo);

        entity.persist();

        return PgAntecipationConfigMapper.toDomain(entity);
    }
}
