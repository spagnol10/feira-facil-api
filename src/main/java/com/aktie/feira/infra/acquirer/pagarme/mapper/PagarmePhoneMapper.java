package com.aktie.feira.infra.acquirer.pagarme.mapper;

import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmePhoneNumberDTO;

public class PagarmePhoneMapper {

    public static PagarmePhoneNumberDTO toPagarme(String phoneStr) {

        if (StringUtil.isNullOrEmpty(phoneStr)) {
            return null;
        }

        var phone = new PagarmePhoneNumberDTO();

        phone.setDdd(phoneStr.replaceAll("[^0-9]", "").substring(0, 2));
        phone.setNumber(phoneStr.replaceAll("[^0-9]", "").substring(2));
        phone.setType("mobile");

        return phone;
    }
}
