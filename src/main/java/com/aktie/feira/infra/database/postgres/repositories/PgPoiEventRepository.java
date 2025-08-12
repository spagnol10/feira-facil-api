package com.aktie.feira.infra.database.postgres.repositories;

import com.aktie.feira.domain.entities.PoiEventBO;
import com.aktie.feira.domain.repositories.IPoiEventRepository;
import com.aktie.feira.infra.database.postgres.mappers.PgPoiEventMapper;
import com.aktie.feira.infra.database.postgres.model.PgPoiPayment;

import jakarta.enterprise.context.ApplicationScoped;

/**
 *
 * @author WSpagnol
 */
@ApplicationScoped
public class PgPoiEventRepository implements IPoiEventRepository {

    @Override
    public PoiEventBO createPoiEvent(PoiEventBO bo) {
        var entity = PgPoiEventMapper.toEntity(bo);

        entity.persist();

        return PgPoiEventMapper.toDomain(entity);
    }

    @Override
    public PoiEventBO updatePoiEvent(PoiEventBO bo) {
        var entity = PgPoiEventMapper.toEntity(bo);

        PgPoiPayment.getEntityManager().merge(entity);

        return PgPoiEventMapper.toDomain(entity);
    }
}
