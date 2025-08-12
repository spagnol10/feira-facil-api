package com.aktie.feira.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CompanySplitBO {

    private Integer id;

    private BigDecimal percentage;

    private String acquirerId;

    private LocalDateTime expirationDate;

    private CompanyBO companyBO;

    public CompanySplitBO(Integer id, BigDecimal percentage, String acquirerId, LocalDateTime expirationDate, CompanyBO companyBO) {
        this.id = id;
        this.percentage = percentage;
        this.acquirerId = acquirerId;
        this.expirationDate = expirationDate;
        this.companyBO = companyBO;
    }

    private CompanySplitBO(CompanySplitBOBuilder builder) {
        this.id = builder.id;
        this.percentage = builder.percentage;
        this.acquirerId = builder.acquirerId;
        this.expirationDate = builder.expirationDate;
        this.companyBO = builder.companyBO;
    }

    public static CompanySplitBOBuilder builder() {
        return new CompanySplitBOBuilder();
    }

    public static class CompanySplitBOBuilder {
        private Integer id;
        private BigDecimal percentage;
        private String acquirerId;
        private LocalDateTime expirationDate;
        private CompanyBO companyBO;

        private CompanySplitBOBuilder() {
        }

        public CompanySplitBOBuilder id(Integer id) {
            this.id = id;
            return this;
        }

        public CompanySplitBOBuilder percentage(BigDecimal percentage) {
            this.percentage = percentage;
            return this;
        }

        public CompanySplitBOBuilder acquirerId(String acquirerId) {
            this.acquirerId = acquirerId;
            return this;
        }

        public CompanySplitBOBuilder expirationDate(LocalDateTime expirationDate) {
            this.expirationDate = expirationDate;
            return this;
        }

        public CompanySplitBOBuilder companyBO(CompanyBO companyBO) {
            this.companyBO = companyBO;
            return this;
        }

        public CompanySplitBO build() {
            return new CompanySplitBO(this);
        }
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigDecimal getPercentage() {
        return percentage;
    }

    public void setPercentage(BigDecimal percentage) {
        this.percentage = percentage;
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

    public CompanyBO getCompanyBO() {
        return companyBO;
    }

    public void setCompanyBO(CompanyBO companyBO) {
        this.companyBO = companyBO;
    }
}
