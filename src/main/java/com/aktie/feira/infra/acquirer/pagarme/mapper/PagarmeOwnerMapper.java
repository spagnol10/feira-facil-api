package com.aktie.feira.infra.acquirer.pagarme.mapper;

import java.time.format.DateTimeFormatter;
import java.util.List;

import com.aktie.feira.domain.dtos.company.CompanyOwnerDTO;
import com.aktie.feira.domain.utils.NumericUtil;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeManagingPartnerDTO;

public class PagarmeOwnerMapper {
    
    public static PagarmeManagingPartnerDTO toPagarme(CompanyOwnerDTO dto) {

        var pgmeDTO = new PagarmeManagingPartnerDTO();
        
        pgmeDTO.setAddress(PagarmeAddress.toDTO(dto.getAddress()));
        pgmeDTO.setEmail(dto.getEmail());
        pgmeDTO.setDocument(dto.getDocument());
        pgmeDTO.setName(dto.getName());
        pgmeDTO.setBirthdate(dto.getBirthdate().format(DateTimeFormatter.ISO_LOCAL_DATE));
        pgmeDTO.setMonthlyIncome(NumericUtil.decimalToIntegerValue(dto.getMonthlyIncome()));
        pgmeDTO.setProfessionalOccupation(dto.getOccupation());
        pgmeDTO.setSelfDeclaredLegalRepresentative(true);

        if (StringUtil.isNotNullOrEmpty(dto.getPhone())) {
            pgmeDTO.setPhoneNumbers(List.of(PagarmePhoneMapper.toPagarme(dto.getPhone())));
        }

        return pgmeDTO;
    }

}
