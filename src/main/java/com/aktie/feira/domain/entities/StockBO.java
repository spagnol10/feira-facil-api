package com.aktie.feira.domain.entities;

/**
 * @author WSpagnol
 */
public class StockBO {

    private Integer id;

    private CompanyBO company;

    private StockBO(Builder builder) {
        this.id = builder.id;
        this.company = builder.company;
    }

    public static class Builder {
        private Integer id;
        private CompanyBO company;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withCompany(CompanyBO company) {
            this.company = company;
            return this;
        }

        public StockBO build() {
            return new StockBO(this);
        }
    }

    public Integer getId() {
        return id;
    }

    public CompanyBO getCompany() {
        return company;
    }
}
