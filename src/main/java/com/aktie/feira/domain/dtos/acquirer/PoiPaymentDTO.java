package com.aktie.feira.domain.dtos.acquirer;

import java.time.LocalDateTime;

/**
 * @author WSpagnol
 */
public class PoiPaymentDTO {

    private Integer id;
    
    private String acquirerOrderId;
    
    private Boolean closed;
    
    private String deviceSerialNumber;
    
    private String displayName;
    
    private int instalments;
    
    private CardTransactionDTO cardTransaction;
    
    private LocalDateTime createdAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAcquirerOrderId() {
        return acquirerOrderId;
    }

    public void setAcquirerOrderId(String acquirerOrderId) {
        this.acquirerOrderId = acquirerOrderId;
    }

    public Boolean getClosed() {
        return closed;
    }

    public void setClosed(Boolean closed) {
        this.closed = closed;
    }

    public String getDeviceSerialNumber() {
        return deviceSerialNumber;
    }

    public void setDeviceSerialNumber(String deviceSerialNumber) {
        this.deviceSerialNumber = deviceSerialNumber;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public CardTransactionDTO getCardTransaction() {
        return cardTransaction;
    }

    public void setCardTransaction(CardTransactionDTO cardTransaction) {
        this.cardTransaction = cardTransaction;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public int getInstalments() {
        return instalments;
    }

    public void setInstalments(int instalments) {
        this.instalments = instalments;
    }
}
