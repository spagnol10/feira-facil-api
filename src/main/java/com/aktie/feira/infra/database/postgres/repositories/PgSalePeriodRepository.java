package com.aktie.feira.infra.database.postgres.repositories;

import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.entities.SalePeriodBO;
import com.aktie.feira.domain.repositories.ISalePeriodRepository;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.model.PgSalePeriod;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class PgSalePeriodRepository implements ISalePeriodRepository {

    @Override
    public SalePeriodBO create(SalePeriodBO bo) {
        var entity = PgSalePeriodMapper.toEntity(bo);

        entity.persist();

        return PgSalePeriodMapper.toDomain(entity);
    }

    @Override
    public SalePeriodBO findSalesPeriodByCompany(UUID id) {
        PgSalePeriod entity = PgSalePeriod.find("company.id", id).firstResult();

        return entity != null ? PgSalePeriodMapper.toDomain(entity) : null;
    }

    @Override
    public SalePeriodBO merge(SalePeriodBO salePeriod) {
        PgSalePeriod entity = PgSalePeriodMapper.toEntity(salePeriod);

        PgSalePeriod.getEntityManager().merge(entity);

        return PgSalePeriodMapper.toDomain(entity);
    }

    @Override
    public SalePeriodBO findById(List<QueryFieldInfoVO> query) {
        var params = Utils.getQueryParams(query);

        var querySalePerio = Utils.createHql(query);

        var entity = PgSalePeriod.find(querySalePerio, params).firstResultOptional();

        if (entity.isPresent()) {
            return PgSalePeriodMapper.toDomain(((PgSalePeriod) entity.get()));
        }

        return null;
    }

}
