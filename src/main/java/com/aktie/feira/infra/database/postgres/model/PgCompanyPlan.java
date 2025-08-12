package com.aktie.feira.infra.database.postgres.model;

import java.math.BigDecimal;

import com.aktie.feira.domain.enums.EnumExpirationTime;
import com.aktie.feira.domain.enums.EnumPlanStatus;
import com.aktie.feira.domain.enums.EnumPlanType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "FF_COMPANY_PLAN")
public class PgCompanyPlan extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    private PgCompany company;

    @Column(name = "NAME")
    private String name;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "TYPE")
    @Enumerated(EnumType.STRING)
    private EnumPlanType type;

    @Column(name = "STATUS")
    @Enumerated(EnumType.STRING)
    private EnumPlanStatus status;
    
    @Column(name = "EXPIRATION_TIME")
    @Enumerated(EnumType.STRING)
    private EnumExpirationTime expirationTime;

    @Column(name = "PERCENTAGE")
    private BigDecimal percentage;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public EnumPlanType getType() {
        return type;
    }

    public void setType(EnumPlanType type) {
        this.type = type;
    }

    public EnumPlanStatus getStatus() {
        return status;
    }

    public void setStatus(EnumPlanStatus status) {
        this.status = status;
    }

    public BigDecimal getPercentage() {
        return percentage;
    }

    public void setPercentage(BigDecimal percentage) {
        this.percentage = percentage;
    }

    public PgCompany getCompany() {
        return company;
    }

    public void setCompany(PgCompany company) {
        this.company = company;
    }

    public EnumExpirationTime getExpirationTime() {
        return expirationTime;
    }

    public void setExpirationTime(EnumExpirationTime expirationTime) {
        this.expirationTime = expirationTime;
    }

}
