package com.aktie.feira.infra.database.postgres.repositories;

import com.aktie.feira.domain.entities.PoiConfigBO;
import com.aktie.feira.domain.repositories.IPoiConfigRepository;
import com.aktie.feira.infra.database.postgres.mappers.PgPoiConfigMapper;
import com.aktie.feira.infra.database.postgres.model.PgPoiConfig;

import jakarta.enterprise.context.ApplicationScoped;

/**
 *
 * @author WSpagnol
 */
@ApplicationScoped
public class PgPoiConfigRepository implements IPoiConfigRepository {

    @Override
    public PoiConfigBO createPoiConfig(PoiConfigBO bo) {
        var entity = PgPoiConfigMapper.toEntity(bo);

        entity.persist();

        return PgPoiConfigMapper.toDomain(entity);
    }

    @Override
    public PoiConfigBO mergePoiConfig(PoiConfigBO bo) {
        var entity = PgPoiConfigMapper.toEntity(bo);

        PgPoiConfig.getEntityManager().merge(entity);

        return PgPoiConfigMapper.toDomain(entity);
    }
}
