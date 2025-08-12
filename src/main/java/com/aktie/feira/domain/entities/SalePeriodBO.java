package com.aktie.feira.domain.entities;

import java.time.LocalDateTime;

/**
 * @author WSpagnol
 */
public class SalePeriodBO {

    private Integer id;

    private CompanyBO company;

    private FairBO fair;

    private LocalDateTime startAt;

    private LocalDateTime endAt;

    private SalePeriodBO(Builder builder) {
        this.id = builder.id;
        this.company = builder.company;
        this.fair = builder.fair;
        this.startAt = builder.startAt;
        this.endAt = builder.endAt != null ? builder.endAt
                : builder.startAt.withHour(23).withMinute(59).withSecond(59).withNano(0);
    }

    public static class Builder {
        private Integer id;
        private CompanyBO company;
        private FairBO fair;
        private LocalDateTime startAt;
        private LocalDateTime endAt;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withCompany(CompanyBO company) {
            this.company = company;
            return this;
        }

        public Builder withFair(FairBO fair) {
            this.fair = fair;
            return this;
        }

        public Builder withStartAt(LocalDateTime startAt) {
            this.startAt = startAt;
            return this;
        }

        public Builder withEndAt(LocalDateTime endAt) {
            this.endAt = endAt;
            return this;
        }

        public SalePeriodBO build() {
            return new SalePeriodBO(this);
        }
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public CompanyBO getCompany() {
        return company;
    }

    public void setCompany(CompanyBO company) {
        this.company = company;
    }

    public FairBO getFair() {
        return fair;
    }

    public void setFair(FairBO fair) {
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
}
