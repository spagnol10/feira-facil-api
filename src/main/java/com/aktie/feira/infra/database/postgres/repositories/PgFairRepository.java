package com.aktie.feira.infra.database.postgres.repositories;

import com.aktie.feira.domain.entities.FairBO;
import com.aktie.feira.domain.repositories.IFairRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.mappers.PgFairMapper;
import com.aktie.feira.infra.database.postgres.model.PgFair;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class PgFairRepository implements IFairRepository {

    @Override
    public FairBO create(FairBO bo) {
        var entity = PgFairMapper.toEntity(bo);

        entity.persist();

        return PgFairMapper.toDomain(entity);
    }

    @Override
    public List<FairBO> findAllBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        var params = Utils.getQueryParams(queryFieldsInfoVO);
        var query = Utils.createHql(queryFieldsInfoVO);

        return ListUtil.stream(PgFair.list(query.toString(), params))
                .map(value -> PgFairMapper.toDomain(((PgFair) value)))
                .collect(Collectors.toList());
    }

    @Override
    public FairBO findFirstBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        return ListUtil.first(findAllBy(queryFieldsInfoVO));
    }

    @Override
    public FairBO merge(FairBO bo) {
        PgFair entity = PgFairMapper.toEntity(bo);

        PgFair.getEntityManager().merge(entity);

        return PgFairMapper.toDomain(entity);
    }


}
