package com.aktie.feira.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.aktie.feira.domain.enums.EnumCardTransactionStatus;

/**
 * @author WSpagnol
 */
public class CardTransactionBO {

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

    private CardTransactionBO(Builder builder) {
        this.id = builder.id;
        this.hookId = builder.hookId;
        this.acquirerChargeId = builder.acquirerChargeId;
        this.amount = builder.amount;
        this.status = builder.status;
        this.cardBrand = builder.cardBrand;
        this.holderName = builder.holderName;
        this.authCode = builder.authCode;
        this.nsu = builder.nsu;
        this.transactionDate = builder.transactionDate;
        this.cancelDate = builder.cancelDate;
    }

    public static class Builder {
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

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withHookId(String hookId) {
            this.hookId = hookId;
            return this;
        }

        public Builder withAcquirerChargeId(String acquirerChargeId) {
            this.acquirerChargeId = acquirerChargeId;
            return this;
        }

        public Builder withAmount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public Builder withStatus(EnumCardTransactionStatus status) {
            this.status = status;
            return this;
        }

        public Builder withCardBrand(String cardBrand) {
            this.cardBrand = cardBrand;
            return this;
        }

        public Builder withHolderName(String holderName) {
            this.holderName = holderName;
            return this;
        }

        public Builder withAuthCode(String authCode) {
            this.authCode = authCode;
            return this;
        }

        public Builder withNsu(String nsu) {
            this.nsu = nsu;
            return this;
        }

        public Builder withTransactionDate(LocalDateTime transactionDate) {
            this.transactionDate = transactionDate;
            return this;
        }

        public Builder withCancelDate(LocalDateTime cancelDate) {
            this.cancelDate = cancelDate;
            return this;
        }

        public CardTransactionBO build() {
            return new CardTransactionBO(this);
        }
    }

    public void handlePay(String acquirerChargeId) {
        this.acquirerChargeId = acquirerChargeId;
    }

    public Integer getId() {
        return id;
    }

    public String getHookId() {
        return hookId;
    }

    public String getAcquirerChargeId() {
        return acquirerChargeId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public EnumCardTransactionStatus getStatus() {
        return status;
    }

    public String getCardBrand() {
        return cardBrand;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getAuthCode() {
        return authCode;
    }

    public String getNsu() {
        return nsu;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public LocalDateTime getCancelDate() {
        return cancelDate;
    }
}
