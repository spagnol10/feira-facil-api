package com.aktie.feira.infra.database.postgres.repositories;

import com.aktie.feira.domain.entities.SplitOrderBO;
import com.aktie.feira.domain.repositories.ISplitOrderRuleRepository;
import com.aktie.feira.infra.database.postgres.mappers.PgSplitOrderMapper;
import com.aktie.feira.infra.database.postgres.model.PgSplitOrder;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.UUID;

@ApplicationScoped
public class PgSplitOrderRuleRepository implements ISplitOrderRuleRepository {

    @Override
    public SplitOrderBO create(SplitOrderBO bo) {
        var entity = PgSplitOrderMapper.toEntity(bo);

        entity.persist();

        return PgSplitOrderMapper.toDomain(entity);
    }

    @Override
    public SplitOrderBO findBy(String companyId) {
        PgSplitOrder splitOrder = PgSplitOrder
                .find("company.id", UUID.fromString(companyId))
                .firstResult();

        if (splitOrder == null){
            return null;
        }

        return PgSplitOrderMapper.toDomain(splitOrder);
    }

}
