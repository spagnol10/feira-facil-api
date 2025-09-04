package com.aktie.feira.domain.dtos.order;

import java.time.LocalDateTime;

import com.aktie.feira.domain.dtos.acquirer.PoiPaymentDTO;
import com.aktie.feira.domain.enums.EnumPaymentStatus;
import com.aktie.feira.domain.enums.EnumPaymentType;

/**
 * @author WSpagnol
 */
public class OrderPaymentDTO {

    private Integer id;

    private EnumPaymentType paymentType;

    private PoiPaymentDTO poiPayment;

    private EnumPaymentStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime reversedAt;

    private LocalDateTime waiverAt;

    private LocalDateTime paidAt;

    private Integer instalments;

    public Integer getInstalments() {
        return instalments;
    }

    public void setInstalments(Integer instalments) {
        this.instalments = instalments;
    }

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

    public PoiPaymentDTO getPoiPayment() {
        return poiPayment;
    }

    public void setPoiPayment(PoiPaymentDTO poiPayment) {
        this.poiPayment = poiPayment;
    }

    public EnumPaymentStatus getStatus() {
        return status;
    }

    public void setStatus(EnumPaymentStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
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
    
}
