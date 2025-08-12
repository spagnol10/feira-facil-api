package com.aktie.feira.infra.database.postgres.model;

import com.aktie.feira.domain.enums.EnumAcquirerStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_ACQUIRER_CONFIG")
public class PgAcquirerConfig extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ACQUIRER_ID", nullable = false)
    private String acquirerId;

    @Enumerated(EnumType.STRING)
    private EnumAcquirerStatus status;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "BANK_ACCOUNT_ID", nullable = false)
    private PgBankAccount bankAccount;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "TRANSFER_CONFIG_ID", nullable = false)
    private PgTransferConfig transferConfig;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "ANTECIPATION_CONFIG_ID", nullable = false)
    private PgAntecipationConfig anticipationConfig;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "POI_CONFIG_ID")
    private PgPoiConfig poiConfig;

    @OneToOne
    @JoinColumn(name = "COMPANY_ID", referencedColumnName = "id")
    private PgCompany company;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAcquirerId() {
        return acquirerId;
    }

    public void setAcquirerId(String acquirerId) {
        this.acquirerId = acquirerId;
    }

    public EnumAcquirerStatus getStatus() {
        return status;
    }

    public void setStatus(EnumAcquirerStatus status) {
        this.status = status;
    }

    public PgBankAccount getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(PgBankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    public PgTransferConfig getTransferConfig() {
        return transferConfig;
    }

    public void setTransferConfig(PgTransferConfig transferConfig) {
        this.transferConfig = transferConfig;
    }

    public PgAntecipationConfig getAnticipationConfig() {
        return anticipationConfig;
    }

    public void setAnticipationConfig(PgAntecipationConfig anticipationConfig) {
        this.anticipationConfig = anticipationConfig;
    }

    public PgPoiConfig getPoiConfig() {
        return poiConfig;
    }

    public void setPoiConfig(PgPoiConfig poiConfig) {
        this.poiConfig = poiConfig;
    }

    public PgCompany getCompany() {
        return company;
    }

    public void setCompany(PgCompany company) {
        this.company = company;
    }

}
