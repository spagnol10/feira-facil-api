package com.aktie.feira.infra.database.postgres.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "FF_SPLIT_ORDER_RULES")
public class PgSlpitOrderRules extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "AMOUNT", nullable = false)
    private BigDecimal amount;

    @Column(name = "PROCESSING_FEE", nullable = false)
    private boolean processingFee;

    @Column(name = "REMAINDER_FEE", nullable = false)
    private boolean remainderFee;

    @Column(name = "CHAGE_BACK_LIABLE", nullable = false)
    private boolean chageBackLiable;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public boolean isProcessingFee() {
        return processingFee;
    }

    public void setProcessingFee(boolean processingFee) {
        this.processingFee = processingFee;
    }

    public boolean isRemainderFee() {
        return remainderFee;
    }

    public void setRemainderFee(boolean remainderFee) {
        this.remainderFee = remainderFee;
    }

    public boolean isChageBackLiable() {
        return chageBackLiable;
    }

    public void setChageBackLiable(boolean chageBackLiable) {
        this.chageBackLiable = chageBackLiable;
    }
}
