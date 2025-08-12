package com.aktie.feira.domain.entities;

import java.math.BigDecimal;

public class SplitOrderRulesBO {

    private Integer id;

    private BigDecimal amount;

    private CompanyBO company;

    private boolean processingFee;

    private boolean remainderFee;

    private boolean chageBackLiable;

    private SplitOrderRulesBO(Builder builder) {
        this.id = builder.id;
        this.amount = builder.amount;
        this.company = builder.company;
        this.processingFee = builder.processingFee;
        this.remainderFee = builder.remainderFee;
        this.chageBackLiable = builder.chageBackLiable;
    }

    public static class Builder {
        private Integer id;
        private BigDecimal amount;
        private CompanyBO company;
        private boolean processingFee;
        private boolean remainderFee;
        private boolean chageBackLiable;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withAmount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public Builder withCompany(CompanyBO company) {
            this.company = company;
            return this;
        }

        public Builder withProcessingFee(boolean processingFee) {
            this.processingFee = processingFee;
            return this;
        }

        public Builder withRemainderFee(boolean remainderFee) {
            this.remainderFee = remainderFee;
            return this;
        }

        public Builder withChageBackLiable(boolean chageBackLiable) {
            this.chageBackLiable = chageBackLiable;
            return this;
        }

        public SplitOrderRulesBO build() {
            return new SplitOrderRulesBO(this);
        }
    }

    public Integer getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public CompanyBO getCompany() {
        return company;
    }

    public boolean isProcessingFee() {
        return processingFee;
    }

    public boolean isRemainderFee() {
        return remainderFee;
    }

    public boolean isChageBackLiable() {
        return chageBackLiable;
    }
}
