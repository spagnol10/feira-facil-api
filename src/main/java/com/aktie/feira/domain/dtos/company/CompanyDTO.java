package com.aktie.feira.domain.dtos.company;

import com.aktie.feira.domain.dtos.acquirer.AcquirerConfigDTO;
import com.aktie.feira.domain.dtos.fair.FairDTO;
import com.aktie.feira.domain.dtos.user.AddressDTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author WSpagnol
 */
public class CompanyDTO {

    private String id;

    private String companyName;

    private String tradingName;

    private String phone;

    private String email;

    private BigDecimal annualRevenue;

    private String document;

    private CompanyOwnerDTO owner;

    private AddressDTO address;

    private List<String> fairsId;

    private List<FairDTO> fairs;

    private AcquirerConfigDTO acquirerConfig;

    private CompanyPlanDTO plan;

    private boolean hasAcquirerConfig;

    private boolean active;

    private boolean organization;

    private LocalDateTime disabledAt;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BigDecimal getAnnualRevenue() {
        return annualRevenue;
    }

    public void setAnnualRevenue(BigDecimal annualRevenue) {
        this.annualRevenue = annualRevenue;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public CompanyOwnerDTO getOwner() {
        return owner;
    }

    public void setOwner(CompanyOwnerDTO owner) {
        this.owner = owner;
    }

    public AddressDTO getAddress() {
        return address;
    }

    public void setAddress(AddressDTO address) {
        this.address = address;
    }

    public List<String> getFairsId() {
        return fairsId;
    }

    public void setFairsId(List<String> fairsId) {
        this.fairsId = fairsId;
    }

    public List<FairDTO> getFairs() {
        return fairs;
    }

    public void setFairs(List<FairDTO> fairs) {
        this.fairs = fairs;
    }

    public AcquirerConfigDTO getAcquirerConfig() {
        return acquirerConfig;
    }

    public void setAcquirerConfig(AcquirerConfigDTO acquirerConfig) {
        this.acquirerConfig = acquirerConfig;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getDisabledAt() {
        return disabledAt;
    }

    public void setDisabledAt(LocalDateTime disabledAt) {
        this.disabledAt = disabledAt;
    }

    public boolean isOrganization() {
        return organization;
    }

    public void setOrganization(boolean organization) {
        this.organization = organization;
    }

    public boolean isHasAcquirerConfig() {
        return hasAcquirerConfig;
    }

    public void setHasAcquirerConfig(boolean hasAcquirerConfig) {
        this.hasAcquirerConfig = hasAcquirerConfig;
    }

    public CompanyPlanDTO getPlan() {
        return plan;
    }

    public void setPlan(CompanyPlanDTO plan) {
        this.plan = plan;
    }
    
}
