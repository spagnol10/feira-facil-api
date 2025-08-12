package com.aktie.feira.infra.database.postgres.repositories;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.aktie.feira.domain.entities.StockBO;
import com.aktie.feira.domain.repositories.IStockRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.mappers.PgStockMapper;
import com.aktie.feira.infra.database.postgres.model.PgStock;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class PgStockRepository implements IStockRepository {

    @Override
    public StockBO create(StockBO bo) {
        PgStock entity = PgStockMapper.toEntity(bo);

        entity.persist();

        return PgStockMapper.toDomain(entity);
    }

    @Override
    public List<StockBO> findAllBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        var params = Utils.getQueryParams(queryFieldsInfoVO);

        var query = Utils.createHql(queryFieldsInfoVO);

        return ListUtil.stream(PgStock.list(query.toString(), params))
                .map(value -> PgStockMapper.toDomain(((PgStock) value)))
                .collect(Collectors.toList());
    }

    @Override
    public List<StockBO> findAll() {
        return ListUtil.stream(PgStock.listAll())
                .map(value -> PgStockMapper.toDomain(((PgStock) value)))
                .collect(Collectors.toList());
    }

    @Override
    public StockBO findFirstBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        return ListUtil.first(findAllBy(queryFieldsInfoVO));
    }

    @Override
    public StockBO merge(StockBO bo) {
        PgStock entity = PgStockMapper.toEntity(bo);

        PgStock.getEntityManager().merge(entity);

        return PgStockMapper.toDomain(entity);
    }

    @Override
    public StockBO findStockByCompanyId(String companyId) {
        PgStock stock = PgStock.find("company.id", UUID.fromString(companyId)).firstResult();

        if (stock == null) {
            return null;
        }

        return PgStockMapper.toDomain(stock);

    }
}
