package com.aktie.feira.infra.database.postgres.repositories;

import java.util.List;
import java.util.stream.Collectors;

import com.aktie.feira.domain.entities.UserBO;
import com.aktie.feira.domain.repositories.IUserRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.mappers.PgUserMapper;
import com.aktie.feira.infra.database.postgres.model.PgUser;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class PgUserRepository implements IUserRepository {

    @Override
    public UserBO create(UserBO bo) {
        var entity = PgUserMapper.toEntity(bo);

        entity.persist();

        return PgUserMapper.toDomain(entity);
    }

    @Override
    public UserBO findFirstBy(List<QueryFieldInfoVO> queryField) {
        return ListUtil.first(findAllBy(queryField));
    }

    @Override
    public UserBO merge(UserBO bo) {
        PgUser entity = PgUserMapper.toEntity(bo);

        PgUser.getEntityManager().merge(entity);

        return PgUserMapper.toDomain(entity);
    }

    @Override
    public List<UserBO> findAllBy(List<QueryFieldInfoVO> queryField) {
        var params = Utils.getQueryParams(queryField);

        var query = Utils.createHql(queryField);

        return ListUtil.stream(PgUser.list(query.toString(), params))
                .map(value -> PgUserMapper.toDomain(((PgUser) value)))
                .collect(Collectors.toList());
    }

}
