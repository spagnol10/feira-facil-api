package com.aktie.feira.domain.entities;

import java.math.BigDecimal;

import com.aktie.feira.domain.enums.EnumExpirationTime;
import com.aktie.feira.domain.enums.EnumPlanStatus;
import com.aktie.feira.domain.enums.EnumPlanType;
import com.aktie.feira.domain.vo.CreatedAtVO;

/**
 * 
 * @author Wellynton Spagnol
 */
public class CompanyPlanBO {

    private Integer id;

    private String name;

    private String description;

    private EnumPlanType type;

    private EnumPlanStatus status;

    private BigDecimal percentage;

    private EnumExpirationTime expirationTime;

    private CreatedAtVO createdAt;

    private CompanyPlanBO(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.description = builder.description;
        this.type = builder.type;
        this.status = builder.status;
        this.percentage = builder.percentage;
        this.expirationTime = builder.expirationTime;
        this.createdAt = builder.createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public void update(EnumPlanStatus newStatus) {
        this.status = newStatus;
    }

    public static class Builder {
        private Integer id;
        private String name;
        private String description;
        private EnumPlanType type;
        private EnumPlanStatus status;
        private BigDecimal percentage;
        private EnumExpirationTime expirationTime;
        private CreatedAtVO createdAt;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withName(String name) {
            this.name = name;
            return this;
        }

        public Builder withDescription(String description) {
            this.description = description;
            return this;
        }

        public Builder withType(EnumPlanType type) {
            this.type = type;
            return this;
        }

        public Builder withStatus(EnumPlanStatus status) {
            this.status = status;
            return this;
        }

        public Builder withPercentage(BigDecimal percentage) {
            this.percentage = percentage;
            return this;
        }

        public Builder withExpirationTime(EnumExpirationTime expirationTime) {
            this.expirationTime = expirationTime;
            return this;
        }
        
        public Builder withCreatedAt(CreatedAtVO createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public CompanyPlanBO build() {
            return new CompanyPlanBO(this);
        }
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public EnumPlanType getType() {
        return type;
    }

    public EnumPlanStatus getStatus() {
        return status;
    }

    public BigDecimal getPercentage() {
        return percentage;
    }

    public EnumExpirationTime getExpirationTime() {
        return expirationTime;
    }

    public CreatedAtVO getCreatedAt() {
        return createdAt;
    }

}
