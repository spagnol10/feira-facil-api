package com.aktie.feira.infra.database.postgres.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.aktie.feira.domain.enums.EnumCardTransactionStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_CARD_TRANSACTION")
public class PgCardTransaction extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "HOOK_ID")
    private String hookId;

    @Column(name = "ACQUIRER_CHARGE_ID")
    private String acquirerChargeId;

    @Column(name = "AMOUNT")
    private BigDecimal amount;

    @Column(name = "STATUS")
    @Enumerated(EnumType.STRING)
    private EnumCardTransactionStatus status;

    @Column(name = "CARD_BRAND")
    private String cardBrand;

    @Column(name = "HOLDER_NAME")
    private String holderName;

    @Column(name = "AUTH_CODE")
    private String authCode;

    @Column(name = "NSU")
    private String nsu;

    @Column(name = "TRANSACTION_DATE")
    private LocalDateTime transactionDate;

    @Column(name = "CANCEL_DATE")
    private LocalDateTime cancelDate;

    @OneToOne
    @JoinColumn(name = "poi_payment_id", referencedColumnName = "id")
    private PgPoiPayment poiPayment;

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

    public PgPoiPayment getPoiPayment() {
        return poiPayment;
    }

    public void setPoiPayment(PgPoiPayment poiPayment) {
        this.poiPayment = poiPayment;
    }
}
