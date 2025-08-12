package com.aktie.feira.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.aktie.feira.domain.enums.EnumOrderStatus;
import com.aktie.feira.domain.vo.UuidVO;

/**
 * @author WSpagnol
 */
public class OrderBO {

    private UuidVO id;

    private UserBO customer;

    private List<OrderItemBO> items;

    private EnumOrderStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private CompanyBO company;

    private SalePeriodBO salePeriod;

    private OrderPaymentBO payment;

    private BigDecimal discount;

    private BigDecimal increase;

    private LocalDate date;

    private String acquirerId;

    private OrderBO(Builder builder) {
        this.id = builder.id;
        this.customer = builder.customer;
        this.items = builder.items;
        this.status = builder.status;
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
        this.company = builder.company;
        this.salePeriod = builder.salePeriod;
        this.payment = builder.payment;
        this.discount = builder.discount;
        this.increase = builder.increase;
        this.date = builder.date;
        this.acquirerId = builder.acquirerId;
    }

    public static class Builder {
        private UuidVO id;
        private UserBO customer;
        private List<OrderItemBO> items;
        private EnumOrderStatus status;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private CompanyBO company;
        private SalePeriodBO salePeriod;
        private OrderPaymentBO payment;
        private BigDecimal discount;
        private BigDecimal increase;
        private LocalDate date;
        private String acquirerId;

        public Builder withId(UuidVO id) {
            this.id = id;
            return this;
        }

        public Builder withCustomer(UserBO customer) {
            this.customer = customer;
            return this;
        }

        public Builder withItems(List<OrderItemBO> items) {
            this.items = items;
            return this;
        }

        public Builder withStatus(EnumOrderStatus status) {
            this.status = status;
            return this;
        }

        public Builder withCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder withUpdatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public Builder withCompany(CompanyBO company) {
            this.company = company;
            return this;
        }

        public Builder withSalePeriod(SalePeriodBO salePeriod) {
            this.salePeriod = salePeriod;
            return this;
        }

        public Builder withPayment(OrderPaymentBO payment) {
            this.payment = payment;
            return this;
        }

        public Builder withDiscount(BigDecimal discount) {
            this.discount = discount;
            return this;
        }

        public Builder withIncrease(BigDecimal increase) {
            this.increase = increase;
            return this;
        }

        public Builder withDate(LocalDate date) {
            this.date = date;
            return this;
        }

        public Builder withAcquirerId(String acquirerId) {
            this.acquirerId = acquirerId;
            return this;
        }

        public OrderBO build() {
            return new OrderBO(this);
        }
    }

    public void handlePay(CardTransactionBO cardTransaction) {
        this.status = EnumOrderStatus.PAID;
        
        this.payment.handlePay(cardTransaction);
    }

    public void handleWaive() {
        this.status = EnumOrderStatus.CANCELED;
        this.payment.handleWaive();
    }

    public void handleReverse() {
        this.status = EnumOrderStatus.REVERSED;
        this.payment.handleReverse();
    }

    public UuidVO getId() {
        return id;
    }

    public UserBO getCustomer() {
        return customer;
    }

    public List<OrderItemBO> getItems() {
        return items;
    }

    public EnumOrderStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public CompanyBO getCompany() {
        return company;
    }

    public SalePeriodBO getSalePeriod() {
        return salePeriod;
    }

    public OrderPaymentBO getPayment() {
        return payment;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public BigDecimal getIncrease() {
        return increase;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getAcquirerId() {
        return acquirerId;
    }
}
