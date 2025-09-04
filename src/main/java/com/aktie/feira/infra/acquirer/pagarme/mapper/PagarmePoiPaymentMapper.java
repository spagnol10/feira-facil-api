package com.aktie.feira.infra.acquirer.pagarme.mapper;

import java.util.List;

import com.aktie.feira.domain.dtos.order.OrderPaymentDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmePoiPaymentDTO;

public class PagarmePoiPaymentMapper {
    
    public static PagarmePoiPaymentDTO toPagarme(OrderPaymentDTO dto) {
        
        var pgmePoyPaymentDTO = new PagarmePoiPaymentDTO();

        pgmePoyPaymentDTO.setVisible(true);
        pgmePoyPaymentDTO.setDevicesSerial(List.of(dto.getPoiPayment().getDeviceSerialNumber()));
        pgmePoyPaymentDTO.setDisplayName("FEIRA-FACIL");
        pgmePoyPaymentDTO.setPaymentSetup(PagarmePaymentSetupMapper.toPagarme(dto));

        return pgmePoyPaymentDTO;
    }

}
