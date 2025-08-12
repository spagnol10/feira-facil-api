package com.aktie.feira.infra.database.postgres.repositories;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.entities.OrderBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.IOrderRepository;
import com.aktie.feira.infra.database.postgres.mappers.PgOrderMapper;
import com.aktie.feira.infra.database.postgres.model.PgOrder;
import com.aktie.feira.infra.utils.exception.AktieException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.NotFoundException;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class PgOrderRepository implements IOrderRepository {

    @Override
    public OrderBO create(OrderBO bo) {
        var panache = PgOrderMapper.toEntity(bo);

        panache.persist();

        return PgOrderMapper.toDomain(panache);
    }

    @Override
    public OrderBO merge(OrderBO bo) {
        var panache = PgOrderMapper.toEntity(bo);

        PgOrder.getEntityManager().merge(panache);

        return PgOrderMapper.toDomain(panache);
    }

    @Override
    public List<OrderBO> listAll(UUID companyId, String status, String userDocument, String startDate, String endDate, int page) {
        if (companyId == null) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Id da Empresa é obrigatório");
        }

        var queryBase = new StringBuilder("SELECT o FROM PgOrder o WHERE o.company.id = :companyId");
        var entityManager = PgOrder.getEntityManager();

        if (status != null && !status.isBlank()) {
            queryBase.append(" AND LOWER(o.status) = LOWER(:status)");
        }
        if (userDocument != null && !userDocument.isBlank()) {
            queryBase.append(" AND o.userDocument = :userDocument");
        }
        if (startDate != null && !startDate.isBlank()) {
            queryBase.append(" AND o.createdAt >= :startDate");
        }
        if (endDate != null && !endDate.isBlank()) {
            queryBase.append(" AND o.createdAt <= :endDate");
        }

        var query = entityManager.createQuery(queryBase.toString(), PgOrder.class)
                .setParameter("companyId", companyId);

        if (status != null && !status.isBlank()) {
            query.setParameter("status", status);
        }
        if (userDocument != null && !userDocument.isBlank()) {
            query.setParameter("userDocument", userDocument);
        }
        if (startDate != null && !startDate.isBlank()) {
            query.setParameter("startDate", LocalDateTime.parse(startDate));
        }
        if (endDate != null && !endDate.isBlank()) {
            query.setParameter("endDate", LocalDateTime.parse(endDate));
        }

        List<PgOrder> orders = query
                .setFirstResult((page - 1) * 10)
                .setMaxResults(10)
                .getResultList();

        return orders.stream().map(PgOrderMapper::toDomain).toList();
    }


    @Override
    public OrderBO findById(UUID id) {
        PgOrder panache = PgOrder.find("id", id).firstResult();

        if (panache == null) {
            throw new NotFoundException("Order ID " + id + " not found!");
        }

        return PgOrderMapper.toDomain(panache);
    }

    @Override
    public void delete(String id) {
        PgOrder panache = PgOrder.findById(id);

        if (panache == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Order");
        }

        panache.delete();
    }

    @Override
    public OrderBO findAcquirerId(String acquirerId) {
        PgOrder panache = PgOrder.find("acquirerTransactionId", acquirerId).firstResult();

        if (panache == null) {
            throw new NotFoundException("Order ID " + acquirerId + " not found!");
        }

        return PgOrderMapper.toDomain(panache);
    }

}
