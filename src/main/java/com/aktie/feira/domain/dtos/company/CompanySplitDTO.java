package com.aktie.feira.domain.dtos.company;

import com.aktie.feira.domain.enums.EnumExpirationTime;

import java.time.LocalDateTime;

public class CompanySplitDTO {

    private Integer id;

    private String percentage;

    private EnumExpirationTime expirationTime;

    private String acquirerId;

    private LocalDateTime expirationDate;

    private CompanyDTO companyDTO;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPercentage() {
        return percentage;
    }

    public void setPercentage(String percentage) {
        this.percentage = percentage;
    }

    public EnumExpirationTime getExpirationTime() {
        return expirationTime;
    }

    public void setExpirationTime(EnumExpirationTime expirationTime) {
        this.expirationTime = expirationTime;
    }

    public String getAcquirerId() {
        return acquirerId;
    }

    public void setAcquirerId(String acquirerId) {
        this.acquirerId = acquirerId;
    }

    public LocalDateTime getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDateTime expirationDate) {
        this.expirationDate = expirationDate;
    }

    public CompanyDTO getCompanyDTO() {
        return companyDTO;
    }

    public void setCompanyDTO(CompanyDTO companyDTO) {
        this.companyDTO = companyDTO;
    }
}
