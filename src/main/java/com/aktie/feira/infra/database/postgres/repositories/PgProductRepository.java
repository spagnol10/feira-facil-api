package com.aktie.feira.infra.database.postgres.repositories;

import java.util.List;
import java.util.stream.Collectors;

import com.aktie.feira.domain.dtos.utils.PageResultDTO;
import com.aktie.feira.domain.entities.ProductBO;
import com.aktie.feira.domain.repositories.IProductRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.mappers.PgProductMapper;
import com.aktie.feira.infra.database.postgres.model.PgProduct;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class PgProductRepository implements IProductRepository {

    @Override
    public ProductBO create(ProductBO bo) {
        var entity = PgProductMapper.toEntity(bo);

        entity.persist();

        return PgProductMapper.toDomain(entity);
    }

    @Override
    public ProductBO merge(ProductBO bo) {
        PgProduct entity = PgProductMapper.toEntity(bo);

        PgProduct.getEntityManager().merge(entity);

        return PgProductMapper.toDomain(entity);
    }

    @Override
    public ProductBO findFirstBy(List<QueryFieldInfoVO> queryField) {
        return ListUtil.first(findAllBy(queryField));
    }

    @Override
    public List<ProductBO> findAllBy(List<QueryFieldInfoVO> queryField) {
        var params = Utils.getQueryParams(queryField);

        var query = Utils.createHql(queryField);

        return ListUtil.stream(PgProduct.list(query.toString(), params))
                .map(value -> PgProductMapper.toDomain(((PgProduct) value)))
                .collect(Collectors.toList());
    }

    @Override
    public PageResultDTO<ProductBO> findAllPaged(List<QueryFieldInfoVO> queryFieldInfoVOs) {
        int pageIndex = getPageFromQuery(queryFieldInfoVOs);
        var pageSize = queryFieldInfoVOs.stream()
                .filter(q -> "pageSize".equals(q.getFieldName()))
                .map(q -> (Integer) q.getFieldValue())
                .findFirst()
                .orElse(8);
        var isInStockSearch = queryFieldInfoVOs.stream()
                .anyMatch(q -> "inStock".equals(q.getFieldName()) && Boolean.TRUE.equals(q.getFieldValue()));

        var filteredQueryFields = queryFieldInfoVOs.stream()
                .filter(q -> !q.getFieldName().equals("page")
                        && !q.getFieldName().equals("pageSize")
                        && !q.getFieldName().equals("inStock"))
                .collect(Collectors.toList());

        var params = Utils.getQueryParams(filteredQueryFields);
        var query = Utils.createHql(filteredQueryFields);
        var hqlLeftStock = """
                INNER JOIN PgStockMovement stock ON stock.product.id = p.id
                """;

        // LEFT JOIN para incluir produtos mesmo sem movimento de estoque
        var hqlQuery = """
                SELECT DISTINCT p FROM PgProduct p
                    %s
                WHERE %s
                """.formatted(isInStockSearch ? hqlLeftStock : "", query);

        var panacheQuery = PgProduct.find(hqlQuery, params);

        var products = ListUtil.stream(panacheQuery.page(pageIndex, pageSize).list())
                .map(value -> PgProductMapper.toDomain((PgProduct) value))
                .collect(Collectors.toList());

        var totalItems = (int) panacheQuery.count();
        var totalPages = (int) Math.ceil((double) totalItems / pageSize);

        return new PageResultDTO<ProductBO>(products, totalPages, totalItems, pageIndex + 1);
    }

    private int getPageFromQuery(List<QueryFieldInfoVO> queryFieldInfoVOs) {
        return queryFieldInfoVOs.stream()
                .filter(q -> "page".equals(q.getFieldName()))
                .mapToInt(q -> (Integer) q.getFieldValue() - 1)
                .findFirst()
                .orElse(0);
    }

}
