package com.aktie.feira.infra.acquirer.pagarme.dto;

import java.util.List;

import jakarta.json.bind.annotation.JsonbProperty;

public class PagarmeManagingPartnerDTO {

    private String name;

    private String email;

    private String document;

    private String birthdate;

    @JsonbProperty("monthly_income")
    private double monthlyIncome;

    @JsonbProperty("professional_occupation")
    private String professionalOccupation;

    @JsonbProperty("self_declared_legal_representative")
    private boolean selfDeclaredLegalRepresentative;

    private PagarmeAddressDTO address;

    @JsonbProperty("phone_numbers")
    private List<PagarmePhoneNumberDTO> phoneNumbers;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public String getProfessionalOccupation() {
        return professionalOccupation;
    }

    public void setProfessionalOccupation(String professionalOccupation) {
        this.professionalOccupation = professionalOccupation;
    }

    public boolean isSelfDeclaredLegalRepresentative() {
        return selfDeclaredLegalRepresentative;
    }

    public void setSelfDeclaredLegalRepresentative(boolean selfDeclaredLegalRepresentative) {
        this.selfDeclaredLegalRepresentative = selfDeclaredLegalRepresentative;
    }

    public PagarmeAddressDTO getAddress() {
        return address;
    }

    public void setAddress(PagarmeAddressDTO address) {
        this.address = address;
    }

    public List<PagarmePhoneNumberDTO> getPhoneNumbers() {
        return phoneNumbers;
    }

    public void setPhoneNumbers(List<PagarmePhoneNumberDTO> phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }
}
