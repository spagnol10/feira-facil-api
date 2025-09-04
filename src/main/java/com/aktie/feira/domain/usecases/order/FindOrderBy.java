package com.aktie.feira.domain.usecases.order;

import java.util.UUID;

import com.aktie.feira.domain.dtos.order.OrderDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.OrderMapper;
import com.aktie.feira.domain.repositories.IOrderRepository;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class FindOrderBy {

    private IOrderRepository repository;

    public FindOrderBy(IOrderRepository repository) {
        this.repository = repository;
    }

    public OrderDTO execute(String id) {
        var order = repository.findById(UUID.fromString(id));

        if (order == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Pedido");
        }

        return OrderMapper.toDTO(order);
    }

}
