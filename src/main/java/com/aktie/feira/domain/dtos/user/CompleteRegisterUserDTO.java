package com.aktie.feira.domain.dtos.user;

import java.time.LocalDate;

import com.aktie.feira.domain.enums.EnumGender;

/**
 * @author WSpagnol
 */
public class CompleteRegisterUserDTO {

    private String email;

    private EnumGender gender;

    private LocalDate birthdate;

    private String document;

    private AddressDTO address;

    public String getEmail() {
        return email;
    }

    public void setEmail(String phone) {
        this.email = phone;
    }

    public EnumGender getGender() {
        return gender;
    }

    public void setGender(EnumGender gender) {
        this.gender = gender;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public AddressDTO getAddress() {
        return address;
    }

    public void setAddress(AddressDTO address) {
        this.address = address;
    }
}
