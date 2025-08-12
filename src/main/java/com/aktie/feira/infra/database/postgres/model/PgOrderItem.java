package com.aktie.feira.infra.database.postgres.model;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_ORDER_ITEM")
public class PgOrderItem extends BaseEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    private PgOrder order;

    @ManyToOne(fetch = FetchType.LAZY)
    private PgProduct product;

    @Column(name = "QUANTITY")
    private BigDecimal quantity;

    @Column(name = "SALE_PRICE")
    private BigDecimal salePrice;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public PgOrder getOrder() {
        return order;
    }

    public void setOrder(PgOrder order) {
        this.order = order;
    }

    public PgProduct getProduct() {
        return product;
    }

    public void setProduct(PgProduct product) {
        this.product = product;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(BigDecimal price) {
        this.salePrice = price;
    }
}
