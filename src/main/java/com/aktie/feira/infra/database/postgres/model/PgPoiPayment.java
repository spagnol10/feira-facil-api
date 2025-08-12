package com.aktie.feira.infra.database.postgres.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_POI_PAYMENT")
public class PgPoiPayment extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ACQUIRER_ORDER_ID")
    private String acquirerOrderId;

    @Column(name = "CLOSED")
    private Boolean closed;

    @Column(name = "DEVICE_SERIAL_NUMBER")
    private String deviceSerialNumber;

    @Column(name = "DISPLAY_NAME")
    private String displayName;

    @Column(name = "INSTALMENTS")
    private Integer instalments;

    @OneToOne(mappedBy = "poiPayment", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private PgCardTransaction cardTransaction;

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

    public Integer getInstalments() {
        return instalments;
    }

    public void setInstalments(Integer instalments) {
        this.instalments = instalments;
    }

    public PgCardTransaction getCardTransaction() {
        return cardTransaction;
    }

    public void setCardTransaction(PgCardTransaction cardTransaction) {
        this.cardTransaction = cardTransaction;
    }
}