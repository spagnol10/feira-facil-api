package com.aktie.feira.infra.database.postgres.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.Formula;

import com.aktie.feira.domain.enums.EnumMeasurementType;
import com.aktie.feira.domain.enums.EnumMeasurementUnit;
import com.aktie.feira.domain.enums.EnumProductCategory;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_PRODUCT")
public class PgProduct extends BaseEntity {

    @Id
    private UUID id;

    @Column(name = "CODE")
    private String code;

    @Column(name = "NAME")
    private String name;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "SELLING_PRICE")
    private BigDecimal sellingPrice;

    @Column(name = "COST_PRICE")
    private BigDecimal costPrice;

    @ManyToOne
    @JoinColumn(name = "COMPANY_ID")
    private PgCompany company;

    @Enumerated(EnumType.STRING)
    @Column(name = "CATEGORY")
    private EnumProductCategory category;

    @Enumerated(EnumType.STRING)
    @Column(name = "MEASUREMENT_TYPE")
    private EnumMeasurementType measurementType;

    @Enumerated(EnumType.STRING)
    @Column(name = "MEASUREMENT_UNIT")
    private EnumMeasurementUnit measurementUnit;

    @Column(name = "IMAGE_URL")
    private String imageUrl;

    @Column(name = "DISABLED_AT")
    private LocalDateTime disabledAt;

    @Column(name = "IS_ACTIVE")
    private boolean isActive;

    @Formula("(SELECT sm.BALANCE FROM FF_STOCK_MOVEMENT sm WHERE sm.PRODUCT_ID = id ORDER BY sm.CREATED_AT DESC LIMIT 1)")
    private BigDecimal stock;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(BigDecimal sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public BigDecimal getCostPrice() {
        return costPrice;
    }

    public BigDecimal getStock() {
        return stock;
    }

    public void setStock(BigDecimal stock) {
        this.stock = stock;
    }

    public void setCostPrice(BigDecimal costPrice) {
        this.costPrice = costPrice;
    }

    public EnumProductCategory getCategory() {
        return category;
    }

    public void setCategory(EnumProductCategory category) {
        this.category = category;
    }

    public EnumMeasurementType getMeasurementType() {
        return measurementType;
    }

    public void setMeasurementType(EnumMeasurementType measurementType) {
        this.measurementType = measurementType;
    }

    public EnumMeasurementUnit getMeasurementUnit() {
        return measurementUnit;
    }

    public void setMeasurementUnit(EnumMeasurementUnit measurementUnit) {
        this.measurementUnit = measurementUnit;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public LocalDateTime getDisabledAt() {
        return disabledAt;
    }

    public void setDisabledAt(LocalDateTime disabledAt) {
        this.disabledAt = disabledAt;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    public PgCompany getCompany() {
        return company;
    }

    public void setCompany(PgCompany company) {
        this.company = company;
    }
}