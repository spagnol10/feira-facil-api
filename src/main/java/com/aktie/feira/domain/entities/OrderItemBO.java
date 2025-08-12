package com.aktie.feira.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.aktie.feira.domain.vo.UuidVO;

/**
 * @author WSpagnol
 */
public class OrderItemBO {

    private UuidVO id;

    private BigDecimal quantity;

    private BigDecimal salePrice;

    private ProductBO product;

    private LocalDateTime createAt;

    private LocalDateTime updateAt;

    private OrderItemBO(Builder builder) {
        this.id = builder.id;
        this.quantity = builder.quantity;
        this.salePrice = builder.salePrice;
        this.product = builder.product;
        this.createAt = builder.createAt;
        this.updateAt = builder.updateAt;
    }

    public static class Builder {
        private UuidVO id;
        private BigDecimal quantity;
        private BigDecimal salePrice;
        private ProductBO product;
        private LocalDateTime createAt;
        private LocalDateTime updateAt;

        public Builder withId(UuidVO id) {
            this.id = id;
            return this;
        }

        public Builder withQuantity(BigDecimal quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder withSalesPrice(BigDecimal salePrice) {
            this.salePrice = salePrice;
            return this;
        }

        public Builder withProduct(ProductBO product) {
            this.product = product;
            return this;
        }

        public Builder withCreateAt(LocalDateTime createAt) {
            this.createAt = createAt;
            return this;
        }

        public Builder withUpdateAt(LocalDateTime updateAt) {
            this.updateAt = updateAt;
            return this;
        }

        public OrderItemBO build() {
            return new OrderItemBO(this);
        }
    }

    public UuidVO getId() {
        return id;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public BigDecimal getSalePrice() {
        return salePrice;
    }

    public ProductBO getProduct() {
        return product;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }
}