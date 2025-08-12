package com.aktie.feira.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.aktie.feira.domain.enums.EnumMovementCategory;
import com.aktie.feira.domain.enums.EnumMovementType;

/**
 *
 * @author WSpagnol
 */
public class StockMovementBO {

    private Integer id;
    
    private EnumMovementType type;
    
    private EnumMovementCategory category;
    
    private ProductBO product;
    
    private BigDecimal balance;

    private BigDecimal quantity;
    
    private LocalDateTime createdAt;
    
    private StockBO stock;

    private StockMovementBO(Builder builder) {
        this.id = builder.id;
        this.type = builder.type;
        this.category = builder.category;
        this.product = builder.product;
        this.balance = builder.balance;
        this.createdAt = builder.createdAt;
        this.stock = builder.stock;
        this.quantity = builder.quantity;
    }
    
    public static class Builder {
        private Integer id;
        private EnumMovementType type;
        private EnumMovementCategory category;
        private ProductBO product;
        private BigDecimal balance;
        private BigDecimal quantity;
        private LocalDateTime createdAt;
        private StockBO stock;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withType(EnumMovementType type) {
            this.type = type;
            return this;
        }

        public Builder withCategory(EnumMovementCategory category) {
            this.category = category;
            return this;
        }

        public Builder withProduct(ProductBO product) {
            this.product = product;
            return this;
        }

        public Builder withBalance(BigDecimal balance) {
            this.balance = balance;
            return this;
        }

        public Builder withQuantity(BigDecimal quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder withCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder withStock(StockBO stock) {
            this.stock = stock;
            return this;
        }

        public StockMovementBO build() {
            return new StockMovementBO(this);
        }
    }

    public Integer getId() {
        return id;
    }

    public EnumMovementType getType() {
        return type;
    }

    public EnumMovementCategory getCategory() {
        return category;
    }

    public ProductBO getProduct() {
        return product;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public StockBO getStock() {
        return stock;
    }
}
