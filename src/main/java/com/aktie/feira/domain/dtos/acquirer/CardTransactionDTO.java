package com.aktie.feira.domain.dtos.acquirer;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.aktie.feira.domain.enums.EnumCardTransactionStatus;

/**
 * @author WSpagnol
 */
public class CardTransactionDTO {

    private Integer id;

    private String hookId;

    private String acquirerChargeId;

    private BigDecimal amount;

    private EnumCardTransactionStatus status;

    private String cardBrand;

    private String holderName;

    private String authCode;

    private String nsu;

    private LocalDateTime transactionDate;

    private LocalDateTime cancelDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getHookId() {
        return hookId;
    }

    public void setHookId(String hookId) {
        this.hookId = hookId;
    }

    public String getAcquirerChargeId() {
        return acquirerChargeId;
    }

    public void setAcquirerChargeId(String acquirerChargeId) {
        this.acquirerChargeId = acquirerChargeId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public EnumCardTransactionStatus getStatus() {
        return status;
    }

    public void setStatus(EnumCardTransactionStatus status) {
        this.status = status;
    }

    public String getCardBrand() {
        return cardBrand;
    }

    public void setCardBrand(String cardBrand) {
        this.cardBrand = cardBrand;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getAuthCode() {
        return authCode;
    }

    public void setAuthCode(String authCode) {
        this.authCode = authCode;
    }

    public String getNsu() {
        return nsu;
    }

    public void setNsu(String nsu) {
        this.nsu = nsu;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public LocalDateTime getCancelDate() {
        return cancelDate;
    }

    public void setCancelDate(LocalDateTime cancelDate) {
        this.cancelDate = cancelDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
