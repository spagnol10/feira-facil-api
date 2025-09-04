package com.aktie.feira.infra.database.postgres.model;

import java.math.BigDecimal;

import com.aktie.feira.domain.enums.EnumMovementCategory;
import com.aktie.feira.domain.enums.EnumMovementType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_STOCK_MOVEMENT")
public class PgStockMovement extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "STOCK_ID", nullable = false)
    private PgStock stock;

    @Enumerated(EnumType.STRING)
    @Column(name = "TYPE", nullable = false)
    private EnumMovementType type;
//
//    @Enumerated(EnumType.STRING)
//    @Column(name = "CATEGORY")
//    private EnumMovementCategory category;

    @ManyToOne
    @JoinColumn(name = "PRODUCT_ID", nullable = false)
    private PgProduct product;

    @Column(name = "BALANCE", nullable = false)
    private BigDecimal balance;

    @Column(name = "QUANTITY", nullable = false)
    private BigDecimal quantity;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public PgStock getStock() {
        return stock;
    }

    public void setStock(PgStock stock) {
        this.stock = stock;
    }

    public EnumMovementType getType() {
        return type;
    }

    public void setType(EnumMovementType type) {
        this.type = type;
    }

//    public EnumMovementCategory getCategory() {
//        return category;
//    }
//
//    public void setCategory(EnumMovementCategory category) {
//        this.category = category;
//    }

    public PgProduct getProduct() {
        return product;
    }

    public void setProduct(PgProduct product) {
        this.product = product;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

}
