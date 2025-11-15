package com.aktie.feira.infra.database.postgres.repositories;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import com.aktie.feira.domain.dtos.StockMovementViewDTO;
import com.aktie.feira.domain.dtos.utils.PageResultDTO;
import com.aktie.feira.domain.entities.ProductBO;
import com.aktie.feira.domain.entities.StockMovementBO;
import com.aktie.feira.domain.repositories.IStockMovementRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.mappers.PgProductMapper;
import com.aktie.feira.infra.database.postgres.mappers.PgStockMovementMapper;
import com.aktie.feira.infra.database.postgres.model.PgProduct;
import com.aktie.feira.infra.database.postgres.model.PgStockMovement;

import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class PgStockMovementRepository implements IStockMovementRepository {

    @Inject
    EntityManager entityManager;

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
    public PageResultDTO<StockMovementBO> findAllMovementsPaged(
            List<QueryFieldInfoVO> queryFields) {

        // 1. Paginação
        int pageIndex = queryFields.stream()
                .filter(q -> "page".equals(q.getFieldName()))
                .map(q -> (Integer) q.getFieldValue() - 1) // zero-based
                .findFirst().orElse(0);

        int pageSize = queryFields.stream()
                .filter(q -> "pageSize".equals(q.getFieldName()))
                .map(q -> (Integer) q.getFieldValue())
                .findFirst().orElse(10);

        // 2. Construir WHERE dinamicamente
        StringBuilder whereClause = new StringBuilder("1=1");
        Map<String, Object> params = new HashMap<>();

        for (QueryFieldInfoVO field : queryFields) {
            switch (field.getFieldName()) {
                case "company.id":
                    whereClause.append(" AND m.stock.company.id = :companyId");
                    params.put("companyId", UUID.fromString(field.getFieldValue().toString()));
                    break;
                case "product.id":
                    whereClause.append(" AND m.product.id = :productId");
                    params.put("productId", UUID.fromString(field.getFieldValue().toString()));
                    break;
                case "type":
                    whereClause.append(" AND m.type = :type");
                    params.put("type", field.getFieldValue());
                    break;
                case "startDate":
                    whereClause.append(" AND m.createdAt >= :startDate");
                    params.put("startDate", field.getFieldValue());
                    break;
                case "endDate":
                    whereClause.append(" AND m.createdAt <= :endDate");
                    params.put("endDate", field.getFieldValue());
                    break;
            }
        }

        // 3. HQL para buscar movimentos com joins
        String hql = """
        SELECT DISTINCT m FROM PgStockMovement m
        JOIN FETCH m.product p
        JOIN FETCH m.stock s
        WHERE %s
        ORDER BY m.createdAt DESC
        """.formatted(whereClause);

        var panacheQuery = PgStockMovement.find(hql, params);

        // 4. Listar movimentos com paginação
        var movements = ListUtil.stream(panacheQuery.page(pageIndex, pageSize).list())
                .map(value -> PgStockMovementMapper.toDomain((PgStockMovement) value))
                .collect(Collectors.toList());

        // 5. Contar total de itens
        String hqlCount = "SELECT COUNT(m) FROM PgStockMovement m WHERE " + whereClause;
        int totalItems = (int) PgStockMovement.find(hqlCount, params).stream().count();
        int totalPages = (int) Math.ceil((double) totalItems / pageSize);

        // 6. Retornar PageResultDTO
        return new PageResultDTO<>(movements, totalPages, totalItems, pageIndex + 1);
    }


    public List<StockMovementViewDTO> findAllWithDetails(String status) {
        String sql = """
        SELECT
            sm.id                    AS movement_id,
            sm.type                  AS movement_type,
            sm.quantity              AS movement_quantity,
            sm.balance               AS movement_balance,
            sm.created_at            AS movement_date,
            p.name                   AS product_name,
            s.id                     AS stock_id,
            c.company_name           AS company_name,
            o.id                     AS order_id,
            o.status                 AS order_status,
            o.discount               AS order_discount,
            o.increase               AS order_increase,
            o.acquirer_transaction_id AS acquirer_transaction_id,
            u.id                     AS user_id,
            u.name                   AS customer_name,
            u.email                  AS customer_email
        FROM ff_stock_movement sm
                 JOIN ff_product p ON sm.product_id = p.id
                 JOIN ff_stock s ON sm.stock_id = s.id
                 JOIN ff_company c ON s.company_id = c.id
                 LEFT JOIN ff_order o ON o.company_id = s.company_id
                 LEFT JOIN ff_user u ON o.customer_id = u.id
        WHERE (:status IS NULL OR o.status = :status)
        ORDER BY sm.created_at DESC
        """;

        @SuppressWarnings("unchecked")
        List<Object[]> results = entityManager
                .createNativeQuery(sql)
                .setParameter("status", status)
                .getResultList();

        return results.stream().map(r -> new StockMovementViewDTO(
                (Integer) r[0],
                (String) r[1],
                (java.math.BigDecimal) r[2],
                (java.math.BigDecimal) r[3],
                r[4] == null ? null : ((java.sql.Timestamp) r[4]).toLocalDateTime(),
                (String) r[5],
                (Integer) r[6],
                (String) r[7],
                (java.util.UUID) r[8],
                (String) r[9],
                (java.math.BigDecimal) r[10],
                (java.math.BigDecimal) r[11],
                (String) r[12],
                (java.util.UUID) r[13],
                (String) r[14],
                (String) r[15]
        )).toList();
    }


    @Override
    public StockMovementBO findFirstBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        return ListUtil.first(findAllBy(queryFieldsInfoVO));
    }

    private int getPageFromQuery(List<QueryFieldInfoVO> queryFieldInfoVOs) {
        return queryFieldInfoVOs.stream()
                .filter(q -> "page".equals(q.getFieldName()))
                .mapToInt(q -> (Integer) q.getFieldValue() - 1)
                .findFirst()
                .orElse(0);
    }
}
