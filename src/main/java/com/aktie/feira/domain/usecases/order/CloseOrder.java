package com.aktie.feira.domain.usecases.order;

import java.util.UUID;

import com.aktie.feira.domain.dtos.order.OrderDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.OrderMapper;
import com.aktie.feira.domain.repositories.IOrderRepository;
import com.aktie.feira.domain.repositories.external.IAcquirerTrxClient;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * 
 * @author WSpagnol
 */
public class CloseOrder {

    private IOrderRepository repository;
    private IAcquirerTrxClient acquirerTransactionRepository;

    public CloseOrder(IOrderRepository repository, IAcquirerTrxClient acquirerTransactionRepository) {
        this.repository = repository;
        this.acquirerTransactionRepository = acquirerTransactionRepository;
    }

    public OrderDTO execute(String orderId) {
        var bo = repository.findById(UUID.fromString(orderId));

        if (bo == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Pedido");
        }

        bo.handleWaive();

        acquirerTransactionRepository.close(bo.getAcquirerId(), "canceled");

        repository.merge(bo);

        return OrderMapper.toDTO(bo);
    }
}

