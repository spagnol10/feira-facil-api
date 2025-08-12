package com.aktie.feira.infra.database.postgres.repositories;

import java.util.List;
import java.util.stream.Collectors;

import com.aktie.feira.domain.entities.AcquirerConfigBO;
import com.aktie.feira.domain.repositories.IAcquirerConfigRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.mappers.PgAcquirerConfigMapper;
import com.aktie.feira.infra.database.postgres.model.PgAcquirerConfig;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class PgAcquirerConfigRepository implements IAcquirerConfigRepository {


    @Override
    public AcquirerConfigBO create(AcquirerConfigBO bo) {
        var entity = PgAcquirerConfigMapper.toEntity(bo);

        entity.persist();

        return PgAcquirerConfigMapper.toDomain(entity);
    }

    @Override
    public AcquirerConfigBO merge(AcquirerConfigBO acquirerConfigBO) {
        var entity = PgAcquirerConfigMapper.toEntity(acquirerConfigBO);

        PgAcquirerConfig.getEntityManager().merge(entity);

        return PgAcquirerConfigMapper.toDomain(entity);
    }

    @Override
    public List<AcquirerConfigBO> findAllBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        var params = Utils.getQueryParams(queryFieldsInfoVO);

        var query = Utils.createHql(queryFieldsInfoVO);

        return ListUtil.stream(PgAcquirerConfig.list(query.toString(), params))
                .map(value -> PgAcquirerConfigMapper.toDomain(((PgAcquirerConfig) value)))
                .collect(Collectors.toList());
    }

    @Override
    public AcquirerConfigBO findFirstBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        return ListUtil.first(findAllBy(queryFieldsInfoVO));
    }
    
}
