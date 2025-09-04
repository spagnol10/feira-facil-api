package com.aktie.feira.domain.dtos.order;

import com.aktie.feira.domain.dtos.company.CompanyDTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class SplitOrderDTO {

    private Integer id;
    
    private String companyId;

    private CompanyDTO company;
    
    private List<SlitOrderRulesDTO> rules;
    
    private LocalDateTime startContractDate;
    
    private BigDecimal softwareFeePorcentage;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String idCompany) {
        this.companyId = idCompany;
    }

    public CompanyDTO getCompany() {
        return company;
    }

    public void setCompany(CompanyDTO company) {
        this.company = company;
    }

    public List<SlitOrderRulesDTO> getRules() {
        return rules;
    }

    public void setRules(List<SlitOrderRulesDTO> rules) {
        this.rules = rules;
    }

    public LocalDateTime getStartContractDate() {
        return startContractDate;
    }

    public void setStartContractDate(LocalDateTime startContractDate) {
        this.startContractDate = startContractDate;
    }

    public BigDecimal getSoftwareFeePorcentage() {
        return softwareFeePorcentage;
    }

    public void setSoftwareFeePorcentage(BigDecimal softwareFeePorcentage) {
        this.softwareFeePorcentage = softwareFeePorcentage;
    }

}
