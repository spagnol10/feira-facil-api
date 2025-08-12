package com.aktie.feira.infra.acquirer.pagarme.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.json.bind.annotation.JsonbProperty;

public class PagarmeRegisterInformationDTO {

    @JsonbProperty("phone_numbers")
    private List<PagarmePhoneNumberDTO> phoneNumbers;

    @JsonbProperty("main_address")
    private PagarmeAddressDTO mainAddress;

    @JsonbProperty("company_name")
    private String companyName;

    @JsonbProperty("trading_name")
    private String tradingName;
    
    private String email;

    private String name;

    private String birthdate;

    private String document;

    @JsonbProperty("monthly_income")
    private int monthlyIncome;

    @JsonbProperty("professional_occupation")
    private String professionalOccupation;

    private String type;

    @JsonbProperty("annual_revenue")
    private int annualRevenue;

    @JsonbProperty("corporation_type")
    private String corporationType;

    @JsonbProperty("founding_date")
    private LocalDate foundingDate;

    @JsonbProperty("managing_partners")
    private List<PagarmeManagingPartnerDTO> managingPartners;

    public List<PagarmePhoneNumberDTO> getPhoneNumbers() {
        return phoneNumbers;
    }

    public void setPhoneNumbers(List<PagarmePhoneNumberDTO> phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }

    public PagarmeAddressDTO getMainAddress() {
        return mainAddress;
    }

    public void setMainAddress(PagarmeAddressDTO mainAddress) {
        this.mainAddress = mainAddress;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getTradingName() {
        return tradingName;
    }

    public void setTradingName(String tradingName) {
        this.tradingName = tradingName;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAnnualRevenue() {
        return annualRevenue;
    }

    public void setAnnualRevenue(int annualRevenue) {
        this.annualRevenue = annualRevenue;
    }

    public String getCorporationType() {
        return corporationType;
    }

    public void setCorporationType(String corporationType) {
        this.corporationType = corporationType;
    }

    public LocalDate getFoundingDate() {
        return foundingDate;
    }

    public void setFoundingDate(LocalDate foundingDate) {
        this.foundingDate = foundingDate;
    }

    public List<PagarmeManagingPartnerDTO> getManagingPartners() {
        return managingPartners;
    }

    public void setManagingPartners(List<PagarmeManagingPartnerDTO> managingPartners) {
        this.managingPartners = managingPartners;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public int getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(int monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public String getProfessionalOccupation() {
        return professionalOccupation;
    }

    public void setProfessionalOccupation(String professionalOccupation) {
        this.professionalOccupation = professionalOccupation;
    }

}
