package com.aktie.feira.infra.database.postgres.model;

import java.time.LocalDateTime;

import com.aktie.feira.domain.enums.EnumPaymentStatus;
import com.aktie.feira.domain.enums.EnumPaymentType;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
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
@Table(name = "FF_ORDER_PAYMENT")
public class PgOrderPayment extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    private EnumPaymentType paymentType;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "POI_PAYMENT", referencedColumnName = "id")
    private PgPoiPayment poiPayment;
    
    @Enumerated(EnumType.STRING)
    private EnumPaymentStatus status;
    
    @Column(name = "REVERSED_AT")
    private LocalDateTime reversedAt;
    
    @Column(name = "WAIVER_AT")
    private LocalDateTime waiverAt;
    
    @Column(name = "PAID_AT")
    private LocalDateTime paidAt;
    
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "ORDER_ID", referencedColumnName = "id")
    private PgOrder order;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public EnumPaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(EnumPaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public PgPoiPayment getPoiPayment() {
        return poiPayment;
    }

    public void setPoiPayment(PgPoiPayment poiPayment) {
        this.poiPayment = poiPayment;
    }

    public EnumPaymentStatus getStatus() {
        return status;
    }

    public void setStatus(EnumPaymentStatus status) {
        this.status = status;
    }

    public LocalDateTime getReversedAt() {
        return reversedAt;
    }

    public void setReversedAt(LocalDateTime reversedAt) {
        this.reversedAt = reversedAt;
    }

    public LocalDateTime getWaiverAt() {
        return waiverAt;
    }

    public void setWaiverAt(LocalDateTime waiverAt) {
        this.waiverAt = waiverAt;
    }

    public LocalDateTime getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(LocalDateTime paidAt) {
        this.paidAt = paidAt;
    }

    public PgOrder getOrder() {
        return order;
    }

    public void setOrder(PgOrder order) {
        this.order = order;
    }
}
