package com.aktie.feira.infra.acquirer.pagarme.mapper;

import com.aktie.feira.domain.dtos.order.OrderPaymentDTO;
import com.aktie.feira.domain.enums.EnumPaymentType;
import com.aktie.feira.domain.utils.EnumUtil;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmePaymentSetupDTO;

public class PagarmePaymentSetupMapper {

    public static PagarmePaymentSetupDTO toPagarme(OrderPaymentDTO dto) {

        var pgmePaymentSetup = new PagarmePaymentSetupDTO();

        var isCredit = EnumUtil.isEquals(dto.getPaymentType(), EnumPaymentType.CREDIT_CARD);

        if (isCredit) {
            pgmePaymentSetup.setInstallments(dto.getInstalments());
            pgmePaymentSetup.setInstallmentType("merchant");
        }

        pgmePaymentSetup.setType(isCredit ? "credit" : "debit");

        return pgmePaymentSetup;
    }

}
