package com.aktie.feira.domain.dtos.sales;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.fair.FairDTO;

import java.time.LocalDateTime;

/**
 * @author WSpagnol
 */
public class SalePeriodDTO {

    private Integer id;

    private CompanyDTO company;

    private String companyId;

    private FairDTO fair;

    private String fairId;

    private LocalDateTime startAt;

    private LocalDateTime endAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public CompanyDTO getCompany() {
        return company;
    }

    public void setCompany(CompanyDTO company) {
        this.company = company;
    }

    public FairDTO getFair() {
        return fair;
    }

    public void setFair(FairDTO fair) {
        this.fair = fair;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }

    public void setStartAt(LocalDateTime startAt) {
        this.startAt = startAt;
    }

    public LocalDateTime getEndAt() {
        return endAt;
    }

    public void setEndAt(LocalDateTime endAt) {
        this.endAt = endAt;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getFairId() {
        return fairId;
    }

    public void setFairId(String fairId) {
        this.fairId = fairId;
    }

}
