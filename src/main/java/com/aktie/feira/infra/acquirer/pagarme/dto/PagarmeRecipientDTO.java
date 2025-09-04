package com.aktie.feira.infra.acquirer.pagarme.dto;

import com.aktie.feira.domain.dtos.user.AddressDTO;

public class PagarmeRecipientDTO {

    private PagarmePhoneNumberDTO phoneNumber;

    private AddressDTO address;

    public PagarmePhoneNumberDTO getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(PagarmePhoneNumberDTO phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public AddressDTO getAddress() {
        return address;
    }

    public void setAddress(AddressDTO address) {
        this.address = address;
    }
}
