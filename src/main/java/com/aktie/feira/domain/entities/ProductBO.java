package com.aktie.feira.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.aktie.feira.domain.enums.EnumMeasurementType;
import com.aktie.feira.domain.enums.EnumMeasurementUnit;
import com.aktie.feira.domain.enums.EnumProductCategory;
import com.aktie.feira.domain.vo.UuidVO;

/**
 * @author WSpagnol
 */
public class ProductBO {

    private UuidVO id;

    private String code;

    private String name;

    private String description;

    private BigDecimal sellingPrice;

    private BigDecimal costPrice;

    private BigDecimal stock;

    private CompanyBO company;

    private EnumMeasurementType measurementType;

    private EnumMeasurementUnit measurementUnit;

    private EnumProductCategory category;

    private String imageUrl;

    private LocalDateTime disabledAt;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private boolean active;

    private ProductBO(Builder builder) {
        this.id = builder.id;
        this.code = builder.code;
        this.name = builder.name;
        this.description = builder.description;
        this.sellingPrice = builder.sellingPrice;
        this.costPrice = builder.costPrice;
        this.stock = builder.stock;
        this.company = builder.company;
        this.measurementType = builder.measurementType;
        this.measurementUnit = builder.measurementUnit;
        this.category = builder.category;
        this.imageUrl = builder.imageUrl;
        this.disabledAt = builder.disabledAt;
        this.createdAt = builder.createdAt != null ? builder.createdAt : LocalDateTime.now();
        this.updatedAt = builder.updatedAt != null ? builder.updatedAt : LocalDateTime.now();
        this.active = builder.active;
    }

    public static class Builder {
        private UuidVO id;
        private String code;
        private String name;
        private String description;
        private BigDecimal sellingPrice;
        private BigDecimal costPrice;
        private BigDecimal stock;
        private CompanyBO company;
        private EnumMeasurementType measurementType;
        private EnumMeasurementUnit measurementUnit;
        private EnumProductCategory category;
        private String imageUrl;
        private LocalDateTime disabledAt;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private boolean active;

        public Builder withId(UuidVO id) {
            this.id = id;
            return this;
        }

        public Builder withCode(String code) {
            this.code = code;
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

        public Builder withSellingPrice(BigDecimal sellingPrice) {
            this.sellingPrice = sellingPrice;
            return this;
        }

        public Builder withCostPrice(BigDecimal costPrice) {
            this.costPrice = costPrice;
            return this;
        }

        public Builder withCompany(CompanyBO company) {
            this.company = company;
            return this;
        }

        public Builder withMeasurementType(EnumMeasurementType measurementType) {
            this.measurementType = measurementType;
            return this;
        }

        public Builder withMeasurementUnit(EnumMeasurementUnit measurementUnit) {
            this.measurementUnit = measurementUnit;
            return this;
        }

        public Builder withCategory(EnumProductCategory category) {
            this.category = category;
            return this;
        }

        public Builder withImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }

        public Builder withDisabledAt(LocalDateTime disabledAt) {
            this.disabledAt = disabledAt;
            return this;
        }

        public Builder withCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder withUpdatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public Builder withStock(BigDecimal stock) {
            this.stock = stock;
            return this;
        }

        public Builder withActive(boolean active) {
            this.active = active;
            return this;
        }

        public ProductBO build() {
            return new ProductBO(this);
        }
    }

    public void handleDisable() {
        this.disabledAt = LocalDateTime.now();
    }

    public UuidVO getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getSellingPrice() {
        return sellingPrice;
    }

    public BigDecimal getCostPrice() {
        return costPrice;
    }

    public BigDecimal getStock() {
        return stock;
    }

    public CompanyBO getCompany() {
        return company;
    }

    public EnumMeasurementType getMeasurementType() {
        return measurementType;
    }

    public EnumMeasurementUnit getMeasurementUnit() {
        return measurementUnit;
    }

    public EnumProductCategory getCategory() {
        return category;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public LocalDateTime getDisabledAt() {
        return disabledAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public boolean getActive() {
        return active;
    }

}
