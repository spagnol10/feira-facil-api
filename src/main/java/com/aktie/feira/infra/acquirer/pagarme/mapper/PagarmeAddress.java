package com.aktie.feira.infra.acquirer.pagarme.mapper;

import com.aktie.feira.domain.dtos.user.AddressDTO;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeAddressDTO;

public class PagarmeAddress {
    
    public static PagarmeAddressDTO toDTO(AddressDTO dto) {
        
        if (dto == null) {
            return null;
        }

        var pagarmeAddress = new PagarmeAddressDTO();

        pagarmeAddress.setStreet(dto.getStreet());
        pagarmeAddress.setNumber(dto.getNumber());
        pagarmeAddress.setReferencePoint("N/A");
        pagarmeAddress.setComplement(StringUtil.isNullOrEmpty(dto.getComplement()) ? "N/A" : dto.getComplement());
        pagarmeAddress.setNeighborhood(dto.getNeighborhood());
        pagarmeAddress.setCity(dto.getCity());
        pagarmeAddress.setState(dto.getState());
        pagarmeAddress.setZipCode(dto.getZipCode());
        
        return pagarmeAddress;
    }

}
