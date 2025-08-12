package com.aktie.feira.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class SplitOrderBO {

    private Integer id;

    private CompanyBO company;

    private List<SplitOrderRulesBO> rules;

    private BigDecimal softwareFeeProcentage;

    private LocalDateTime startContractDate;

    private SplitOrderBO(Builder builder) {
        this.id = builder.id;
        this.company = builder.company;
        this.rules = builder.rules;
        this.startContractDate = builder.startContractDate;
        this.softwareFeeProcentage = builder.softwareFeeProcentage;
    }

    public static class Builder {
        private Integer id;
        private CompanyBO company;
        private List<SplitOrderRulesBO> rules;
        private BigDecimal softwareFeeProcentage;
        private LocalDateTime startContractDate;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withCompany(CompanyBO company) {
            this.company = company;
            return this;
        }

        public Builder withRules(List<SplitOrderRulesBO> rules) {
            this.rules = rules;
            return this;
        }

        public Builder withStartContractDate(LocalDateTime startContractDate) {
            this.startContractDate = startContractDate;
            return this;
        }

        public Builder withSoftwareFeeProcentage(BigDecimal softwareFeeProcentage) {
            this.softwareFeeProcentage = softwareFeeProcentage;
            return this;
        }

        public SplitOrderBO build() {
            return new SplitOrderBO(this);
        }
    }

    public Integer getId() {
        return id;
    }

    public CompanyBO getCompany() {
        return company;
    }

    public List<SplitOrderRulesBO> getRules() {
        return rules;
    }

    public LocalDateTime getStartContractDate() {
        return startContractDate;
    }

    public BigDecimal getSoftwareFeeProcentage() {
        return softwareFeeProcentage;
    }
}
