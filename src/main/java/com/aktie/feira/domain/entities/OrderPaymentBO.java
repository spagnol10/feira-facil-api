package com.aktie.feira.domain.entities;

import java.time.LocalDateTime;

import com.aktie.feira.domain.enums.EnumPaymentStatus;
import com.aktie.feira.domain.enums.EnumPaymentType;

/**
 * @author WSpagnol
 */
public class OrderPaymentBO {

    private Integer id;

    private EnumPaymentType paymentType;

    private PoiPaymentBO poiPayment;

    private EnumPaymentStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime reversedAt;

    private LocalDateTime waiverAt;

    private LocalDateTime paidAt;

    private Integer instalments;

    private OrderPaymentBO(Builder builder) {
        this.id = builder.id;
        this.paymentType = builder.paymentType;
        this.poiPayment = builder.poiPayment;
        this.status = builder.status;
        this.createdAt = builder.createdAt;
        this.reversedAt = builder.reversedAt;
        this.waiverAt = builder.waiverAt;
        this.paidAt = builder.paidAt;
        this.instalments = builder.instalments;
    }

    public static class Builder {
        private Integer id;
        private EnumPaymentType paymentType;
        private PoiPaymentBO poiPayment;
        private EnumPaymentStatus status;
        private LocalDateTime createdAt;
        private LocalDateTime reversedAt;
        private LocalDateTime waiverAt;
        private LocalDateTime paidAt;
        private Integer instalments;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withPaymentType(EnumPaymentType paymentType) {
            this.paymentType = paymentType;
            return this;
        }

        public Builder withPoiPayment(PoiPaymentBO poiPayment) {
            this.poiPayment = poiPayment;
            return this;
        }

        public Builder withStatus(EnumPaymentStatus status) {
            this.status = status;
            return this;
        }

        public Builder withCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder withReversedAt(LocalDateTime reversedAt) {
            this.reversedAt = reversedAt;
            return this;
        }

        public Builder withWaiverAt(LocalDateTime waiverAt) {
            this.waiverAt = waiverAt;
            return this;
        }

        public Builder withPaidAt(LocalDateTime paidAt) {
            this.paidAt = paidAt;
            return this;
        }

        public Builder withInstalments(Integer instalments) {
            this.instalments = instalments;
            return this;
        }

        public OrderPaymentBO build() {
            return new OrderPaymentBO(this);
        }
    }

    public void handlePay(CardTransactionBO cardTransaction) {
        this.paidAt = LocalDateTime.now();
        this.status = EnumPaymentStatus.PAID;

        this.poiPayment.handlePay(cardTransaction);
    }

    public void handleWaive() {
        this.waiverAt = LocalDateTime.now();
        this.status = EnumPaymentStatus.WAIVER;
    }

    public void handleReverse() {
        this.reversedAt = LocalDateTime.now();
        this.status = EnumPaymentStatus.REVERSED;
    }

    public Integer getId() {
        return id;
    }

    public EnumPaymentType getPaymentType() {
        return paymentType;
    }

    public PoiPaymentBO getPoiPayment() {
        return poiPayment;
    }

    public EnumPaymentStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getReversedAt() {
        return reversedAt;
    }

    public LocalDateTime getWaiverAt() {
        return waiverAt;
    }

    public LocalDateTime getPaidAt() {
        return paidAt;
    }

    public Integer getInstalments() {
        return instalments;
    }
}
