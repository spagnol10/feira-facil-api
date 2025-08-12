package com.aktie.feira.infra.database.postgres.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_SPLIT_ORDER")
public class PgSplitOrder extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COMPANY_ID", nullable = false)
    private PgCompany company;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    private List<PgSlpitOrderRules> rules;

    @Column(name = "SOFTWARE_FEE_PERCENTAGE", nullable = false)
    private BigDecimal softwareFeePercentage;

    @Column(name = "START_CONTRACT_DATE", nullable = false)
    private LocalDateTime startContractDate;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public PgCompany getCompany() {
        return company;
    }

    public void setCompany(PgCompany company) {
        this.company = company;
    }

    public List<PgSlpitOrderRules> getRules() {
        return rules;
    }

    public void setRules(List<PgSlpitOrderRules> rules) {
        this.rules = rules;
    }

    public void setSoftwareFeePercentage(BigDecimal softwareFeePercentage) {
        this.softwareFeePercentage = softwareFeePercentage;
    }
    public BigDecimal getSoftwareFeePercentage() {
        return softwareFeePercentage;
    }

    public LocalDateTime getStartContractDate() {
        return startContractDate;
    }

    public void setStartContractDate(LocalDateTime startContractDate) {
        this.startContractDate = startContractDate;
    }
}