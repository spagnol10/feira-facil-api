package com.aktie.feira.infra.acquirer.pagarme.mapper;

import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeCustomerDTO;

public class PagarmeCustomerMapper {
 
    public static PagarmeCustomerDTO toPagarme(UserDTO dto) {

        var pgmeCustomerDTO = new PagarmeCustomerDTO();

        pgmeCustomerDTO.setName(dto.getName());
        
        if (StringUtil.isNotNullOrEmpty(dto.getEmail())) {
            pgmeCustomerDTO.setEmail(dto.getEmail());
        }
        
        if (StringUtil.isNotNullOrEmpty(dto.getDocument())) {
            pgmeCustomerDTO.setType("individual");
            pgmeCustomerDTO.setDocument(dto.getDocument());
            pgmeCustomerDTO.setDocumentType("CPF");
        }

        return pgmeCustomerDTO;
    }

}
