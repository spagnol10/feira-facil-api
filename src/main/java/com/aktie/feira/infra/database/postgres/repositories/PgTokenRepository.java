package com.aktie.feira.infra.database.postgres.repositories;

import com.aktie.feira.domain.entities.TokenBO;
import com.aktie.feira.domain.repositories.ITokenRepository;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.mappers.PgConfirmTokenMapper;
import com.aktie.feira.infra.database.postgres.model.PgConfirmToken;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class PgTokenRepository implements ITokenRepository {

    @Override
    public TokenBO findByToken(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        var params = Utils.getQueryParams(queryFieldsInfoVO);

        var query = Utils.createHql(queryFieldsInfoVO);

        var entity = PgConfirmToken.find(query, params).firstResultOptional();

        if (entity.isPresent()) {
            return PgConfirmTokenMapper.toDomain(((PgConfirmToken) entity.get()));
        }

        return null;
    }

    @Override
    public TokenBO persist(TokenBO data) {
        var entity = PgConfirmTokenMapper.toEntity(data);

        entity.persist();

        return PgConfirmTokenMapper.toDomain(entity);
    }
}
