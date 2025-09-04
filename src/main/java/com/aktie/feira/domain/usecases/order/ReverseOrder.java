package com.aktie.feira.domain.usecases.order;

import java.util.Objects;
import java.util.UUID;

import com.aktie.feira.domain.dtos.order.OrderDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.OrderMapper;
import com.aktie.feira.domain.repositories.IOrderRepository;
import com.aktie.feira.domain.repositories.external.IAcquirerTrxClient;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * 
 * @author WSpagnol
 */
public class ReverseOrder {

    private IOrderRepository repository;
    private IAcquirerTrxClient acquirerTransactionRepository;

    public ReverseOrder(IOrderRepository repository, IAcquirerTrxClient acquirerTransactionRepository) {
        this.repository = repository;
        this.acquirerTransactionRepository = acquirerTransactionRepository;
    }

    public OrderDTO execute(String orderId) {
        var bo = repository.findById(UUID.fromString(orderId));

        if (bo == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Pedido");
        }

        bo.handleReverse();

        if (Objects.isNull(bo.getPayment())
                || Objects.isNull(bo.getPayment().getPoiPayment())
                || bo.getPayment().getPoiPayment().getCardTransaction() == null
                || StringUtil.isNullOrEmpty(bo.getPayment().getPoiPayment().getCardTransaction().getAcquirerChargeId())) {
            throw new AktieException(EnumErrorCode.ERRO_NEGOCIO, "Não foi possível reverter o pagamento, pois não há transação de cartão associada ao pedido.");
        }

        if (bo.getPayment().getPoiPayment() != null
                && StringUtil.isNotNullOrEmpty(bo.getPayment().getPoiPayment().getCardTransaction().getAcquirerChargeId())) {
            acquirerTransactionRepository.reverse(
                    bo.getPayment().getPoiPayment().getCardTransaction().getAcquirerChargeId());
        }

        repository.merge(bo);

        return OrderMapper.toDTO(bo);
    }
}
