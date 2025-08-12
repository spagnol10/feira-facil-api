package com.aktie.feira.infra.database.postgres.repositories;

import com.aktie.feira.domain.entities.CompanySplitBO;
import com.aktie.feira.domain.repositories.ICompanySplitRepository;
import com.aktie.feira.infra.database.postgres.mappers.PgCompanySplitMapper;
import com.aktie.feira.infra.database.postgres.model.PgCompanySplit;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PgCompanySplitRepository implements ICompanySplitRepository {

    @Override
    public CompanySplitBO create(CompanySplitBO bo) {
        final PgCompanySplit entity = PgCompanySplitMapper.toEntity(bo);

        entity.persist();

        return PgCompanySplitMapper.toDomain(entity);
    }

}
