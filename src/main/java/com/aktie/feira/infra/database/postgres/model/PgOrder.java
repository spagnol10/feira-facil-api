package com.aktie.feira.infra.database.postgres.model;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.enums.EnumOrderStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_ORDER")
public class PgOrder extends BaseEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    private PgUser customer;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<PgOrderItem> items;

    @Column(name = "STATUS")
    @Enumerated(EnumType.STRING)
    private EnumOrderStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    private PgCompany company;

//    @ManyToOne(fetch = FetchType.LAZY)
//    private PgSalePeriod salePeriod;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "orderPayment", referencedColumnName = "id")
    private PgOrderPayment orderPayment;

    @Column(name = "DISCOUNT", precision = 10, scale = 2)
    private BigDecimal discount;

    @Column(name = "INCREASE", precision = 10, scale = 2)
    private BigDecimal increase;

    @Column(name = "ACQUIRER_TRANSACTION_ID")
    private String acquirerTransactionId;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public PgUser getCustomer() {
        return customer;
    }

    public void setCustomer(PgUser customer) {
        this.customer = customer;
    }

    public List<PgOrderItem> getItems() {
        return items;
    }

    public void setItems(List<PgOrderItem> items) {
        this.items = items;
    }

    public EnumOrderStatus getStatus() {
        return status;
    }

    public void setStatus(EnumOrderStatus status) {
        this.status = status;
    }

    public PgCompany getCompany() {
        return company;
    }

    public void setCompany(PgCompany company) {
        this.company = company;
    }

//    public PgSalePeriod getSalePeriod() {
//        return salePeriod;
//    }
//
//    public void setSalePeriod(PgSalePeriod salePeriod) {
//        this.salePeriod = salePeriod;
//    }

    public PgOrderPayment getOrderPayment() {
        return orderPayment;
    }

    public void setOrderPayment(PgOrderPayment payment) {
        this.orderPayment = payment;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getIncrease() {
        return increase;
    }

    public void setIncrease(BigDecimal increase) {
        this.increase = increase;
    }

    public String getAcquirerTransactionId() {
        return acquirerTransactionId;
    }

    public void setAcquirerTransactionId(String acquirerTransactionId) {
        this.acquirerTransactionId = acquirerTransactionId;
    }
}
