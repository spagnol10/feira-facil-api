package com.aktie.feira.infra.database.postgres.repositories;

import java.util.List;
import java.util.stream.Collectors;

import com.aktie.feira.domain.entities.StockMovementBO;
import com.aktie.feira.domain.repositories.IStockMovementRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.mappers.PgStockMovementMapper;
import com.aktie.feira.infra.database.postgres.model.PgStockMovement;

import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class PgStockMovementRepository implements IStockMovementRepository {

    @Override
    public StockMovementBO create(StockMovementBO bo) {
        PgStockMovement entity = PgStockMovementMapper.toEntity(bo);

        entity.persist();

        return PgStockMovementMapper.toDomain(entity);
    }

    @Override
    public List<StockMovementBO> findAllBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        var params = Utils.getQueryParams(queryFieldsInfoVO);

        var query = Utils.createHql(queryFieldsInfoVO);

        return ListUtil.stream(PgStockMovement.list(query.toString(), params))
                .map(value -> PgStockMovementMapper.toDomain(((PgStockMovement) value)))
                .collect(Collectors.toList());
    }

    @Override
    public List<StockMovementBO> findLastMovBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        var params = Utils.getQueryParams(queryFieldsInfoVO);
        var query = Utils.createHql(queryFieldsInfoVO);
        var baseQuery = """
                    SELECT m FROM PgStockMovement m
                    WHERE m.id IN (
                        SELECT MAX(m2.id) FROM PgStockMovement m2
                        WHERE
                """.concat(query).concat(" GROUP BY m2.product)");

        return ListUtil.stream(PgStockMovement.list(baseQuery.toString(), Sort.descending("id"), params))
                .map(value -> PgStockMovementMapper.toDomain(((PgStockMovement) value)))
                .collect(Collectors.toList());
    }

    @Override
    public StockMovementBO findFirstBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        return ListUtil.first(findAllBy(queryFieldsInfoVO));
    }

}
