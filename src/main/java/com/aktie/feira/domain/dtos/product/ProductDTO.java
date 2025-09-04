package com.aktie.feira.domain.dtos.product;

import java.math.BigDecimal;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.enums.EnumMeasurementType;
import com.aktie.feira.domain.enums.EnumMeasurementUnit;
import com.aktie.feira.domain.enums.EnumProductCategory;

/**
 * @author WSpagnol
 */
public class ProductDTO {

    private String id;

    private String code;

    private String name;

    private String description;

    private BigDecimal sellingPrice;

    private BigDecimal costPrice;

    private String companyId;

    private CompanyDTO company;

    private EnumMeasurementType measurementType;

    private EnumMeasurementUnit measurementUnit;

    private EnumProductCategory category;

    private String imageUrl;

    private BigDecimal stock;

    private boolean active;

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public void setCostPrice(BigDecimal costPrice) {
        this.costPrice = costPrice;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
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

    public EnumProductCategory getCategory() {
        return category;
    }

    public void setCategory(EnumProductCategory category) {
        this.category = category;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public CompanyDTO getCompany() {
        return company;
    }

    public void setCompany(CompanyDTO company) {
        this.company = company;
    }

    public BigDecimal getStock() {
        return stock;
    }

    public void setStock(BigDecimal stock) {
        this.stock = stock;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
    
}