package com.aktie.feira.infra.database.postgres.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_COMPANY")
public class PgCompany extends BaseEntity {

    @Id
    private UUID id;

    @Column(name = "COMPANY_NAME")
    private String companyName;

    @Column(name = "TRADING_NAME", nullable = false)
    private String tradingName;

    @Column(name = "PHONE")
    private String phone;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "ANNUAL_REVENUE")
    private BigDecimal annualRevenue;

    @Column(name = "OCCUPATION")
    private String occupation;

    @Column(name = "DOCUMENT", unique = true)
    private String document;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "ADDRESS_ID", referencedColumnName = "id")
    private PgAddress address;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "OWNER_ID", referencedColumnName = "id", nullable = true)
    private PgCompanyOwner owner;

    @ManyToMany
    @JoinTable(name = "FF_COMPANY_FAIR", joinColumns = @JoinColumn(name = "COMPANY_ID"), inverseJoinColumns = @JoinColumn(name = "FAIR_ID"))
    private List<PgFair> fairs;

    @Column(name = "ORGANIZATION")
    private boolean organization;

    @OneToOne(mappedBy = "company", cascade = CascadeType.ALL)
    private PgAcquirerConfig acquirerConfig;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private List<PgCompanyPlan> plans;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private List<PgCompanySplit> splits;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getTradingName() {
        return tradingName;
    }

    public void setTradingName(String tradingName) {
        this.tradingName = tradingName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BigDecimal getAnnualRevenue() {
        return annualRevenue;
    }

    public void setAnnualRevenue(BigDecimal annualRevenue) {
        this.annualRevenue = annualRevenue;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public PgAddress getAddress() {
        return address;
    }

    public void setAddress(PgAddress address) {
        this.address = address;
    }

    public List<PgFair> getFairs() {
        return fairs;
    }

    public void setFairs(List<PgFair> fairs) {
        this.fairs = fairs;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public PgAcquirerConfig getAcquirerConfig() {
        return acquirerConfig;
    }

    public void setAcquirerConfig(PgAcquirerConfig acquirerConfig) {
        this.acquirerConfig = acquirerConfig;
    }

    public PgCompanyOwner getOwner() {
        return owner;
    }

    public void setOwner(PgCompanyOwner owner) {
        this.owner = owner;
    }

    public boolean isActive() {
        return this.getDisabledAt() == null;
    }

    public boolean isOrganization() {
        return organization;
    }

    public void setOrganization(boolean organization) {
        this.organization = organization;
    }

    public List<PgCompanyPlan> getPlans() {
        return plans;
    }

    public void setPlans(List<PgCompanyPlan> plans) {
        this.plans = plans;
    }

    public List<PgCompanySplit> getSplits() {
        return splits;
    }

    public void setSplits(List<PgCompanySplit> splits) {
        this.splits = splits;
    }
}