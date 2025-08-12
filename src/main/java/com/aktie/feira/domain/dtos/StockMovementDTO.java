package com.aktie.feira.domain.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.aktie.feira.domain.enums.EnumMovementCategory;
import com.aktie.feira.domain.enums.EnumMovementType;

/**
 * @author WSpagnol
 */
public class StockMovementDTO {

    private Integer id;
    
    private EnumMovementType type;
    
    private EnumMovementCategory category;
    
    private String productId;
    
    private ProductDTO product;
    
    private BigDecimal balance;

    private BigDecimal quantity;
    
    private LocalDateTime createdAt;
    
    private StockDTO stock;
    
    private String companyId;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public EnumMovementType getType() {
        return type;
    }

    public void setType(EnumMovementType type) {
        this.type = type;
    }

    public EnumMovementCategory getCategory() {
        return category;
    }

    public void setCategory(EnumMovementCategory category) {
        this.category = category;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String idProduct) {
        this.productId = idProduct;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public ProductDTO getProduct() {
        return product;
    }

    public void setProduct(ProductDTO product) {
        this.product = product;
    }

    public StockDTO getStock() {
        return stock;
    }

    public void setStock(StockDTO stock) {
        this.stock = stock;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

}
