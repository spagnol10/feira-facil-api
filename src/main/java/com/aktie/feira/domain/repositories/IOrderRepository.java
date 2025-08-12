package com.aktie.feira.domain.repositories;

import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.entities.OrderBO;

/**
 * @author WSpagnol
 */
public interface IOrderRepository {

    OrderBO create(OrderBO bo);

    OrderBO merge(OrderBO bo);

    List<OrderBO> listAll(UUID companyId, String status, String userDocument, String startDate, String endDate, int page);

    OrderBO findById(UUID id);

    OrderBO findAcquirerId(String acquirerId);

    void delete(String id);

}
