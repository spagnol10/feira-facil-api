package com.aktie.feira.infra.acquirer.pagarme.mapper;

import java.math.BigDecimal;
import java.util.List;

import com.aktie.feira.domain.dtos.order.OrderDTO;
import com.aktie.feira.domain.utils.NumericUtil;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeOrderDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeOrderItemDTO;

public class PagarmeOrderMapper {

    public static PagarmeOrderDTO toPagarme(OrderDTO dto) {

        var pgmeOrderDTO = new PagarmeOrderDTO();
        var totalAmount = dto.getItems().stream()
                .map(item -> {
                    return item.getSalePrice().multiply(item.getQuantity());
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .add(dto.getIncrease()).subtract(dto.getDiscount());

        var item = new PagarmeOrderItemDTO();

        item.setAmount(NumericUtil.decimalToIntegerValue(totalAmount));
        item.setCode(dto.getId());
        item.setDescription("PV-".concat(dto.getId()));
        item.setQuantity(1);

        pgmeOrderDTO.setItems(List.of(item));
        pgmeOrderDTO.setCustomer(PagarmeCustomerMapper.toPagarme(dto.getCustomer()));
        pgmeOrderDTO.setClosed(false);
        pgmeOrderDTO.setPoiPayment(PagarmePoiPaymentMapper.toPagarme(dto.getPayment()));

        return pgmeOrderDTO;
    }

}
