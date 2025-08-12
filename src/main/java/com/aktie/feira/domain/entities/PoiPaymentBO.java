package com.aktie.feira.domain.entities;

import java.time.LocalDateTime;

/**
 * @author WSpagnol
 */
public class PoiPaymentBO {

    private Integer id;

    private String acquirerOrderId;

    private Boolean closed;

    private String deviceSerialNumber;

    private String displayName;

    private Integer instalments;

    private CardTransactionBO cardTransaction;

    private LocalDateTime createdAt;

    public PoiPaymentBO(Builder builder) {
        this.id = builder.id;
        this.acquirerOrderId = builder.acquirerOrderId;
        this.closed = builder.closed;
        this.deviceSerialNumber = builder.deviceSerialNumber;
        this.displayName = builder.displayName;
        this.instalments = builder.instalments;
        this.cardTransaction = builder.cardTransaction;
        this.createdAt = builder.createdAt;
    }

    public static class Builder {
        private Integer id;
        private String acquirerOrderId;
        private Boolean closed;
        private String deviceSerialNumber;
        private String displayName;
        private Integer instalments;
        private CardTransactionBO cardTransaction;
        private LocalDateTime createdAt;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withAcquirerOrderId(String acquirerOrderId) {
            this.acquirerOrderId = acquirerOrderId;
            return this;
        }

        public Builder withClosed(Boolean closed) {
            this.closed = closed;
            return this;
        }

        public Builder withDeviceSerialNumber(String deviceSerialNumber) {
            this.deviceSerialNumber = deviceSerialNumber;
            return this;
        }

        public Builder withDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        public Builder withInstalments(Integer instalments) {
            this.instalments = instalments;
            return this;
        }

        public Builder withCardTransaction(CardTransactionBO cardTransaction) {
            this.cardTransaction = cardTransaction;
            return this;
        }

        public Builder withCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public PoiPaymentBO build() {
            return new PoiPaymentBO(this);
        }
    }

    public void handlePay(CardTransactionBO cardTransaction) {
        this.cardTransaction = cardTransaction;
    }

    public Integer getId() {
        return id;
    }

    public String getAcquirerOrderId() {
        return acquirerOrderId;
    }

    public Boolean getClosed() {
        return closed;
    }

    public String getDeviceSerialNumber() {
        return deviceSerialNumber;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Integer getInstalments() {
        return instalments;
    }

    public CardTransactionBO getCardTransaction() {
        return cardTransaction;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
