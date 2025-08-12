package com.aktie.feira.infra.database.postgres.repositories;

import com.aktie.feira.domain.entities.TransferConfigBO;
import com.aktie.feira.domain.repositories.ITransferConfigRepository;
import com.aktie.feira.infra.database.postgres.mappers.PgTransferConfigMapper;
import com.aktie.feira.infra.database.postgres.model.PgTransferConfig;

import jakarta.enterprise.context.ApplicationScoped;

/**
 *
 * @author WSpagnol
 */
@ApplicationScoped
public class PgTransferConfigRepository implements ITransferConfigRepository {
    @Override
    public TransferConfigBO createTransferConfig(TransferConfigBO transferConfigBO) {
        var entity = PgTransferConfigMapper.toEntity(transferConfigBO);

        entity.persist();

        return PgTransferConfigMapper.toDomain(entity);
    }

    @Override
    public TransferConfigBO mergeTransferConfig(TransferConfigBO transferConfigBO) {
        var entity = PgTransferConfigMapper.toEntity(transferConfigBO);

        PgTransferConfig.getEntityManager().merge(entity);

        return PgTransferConfigMapper.toDomain(entity);
    }
}
