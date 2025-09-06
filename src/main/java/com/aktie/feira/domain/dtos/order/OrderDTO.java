package com.aktie.feira.domain.dtos.order;

import java.math.BigDecimal;
import java.util.List;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.enums.EnumOrderStatus;

/**
 * @author : WSpagnol
 */
public class OrderDTO {

    private String id;

    private String customerId;

    private UserDTO customer;

    private BigDecimal discount;

    private BigDecimal increase;

    private List<OrderItemDTO> items;

    private EnumOrderStatus status;

    private String companyId;

    private CompanyDTO company;

    private OrderPaymentDTO payment;

    private String acquirerTrxId;

    // private String idSalePeriod;
    // private SalePeriodDTO salePeriod;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String idCustomer) {
        this.customerId = idCustomer;
    }

    public UserDTO getCustomer() {
        return customer;
    }

    public void setCustomer(UserDTO customer) {
        this.customer = customer;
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

    public List<OrderItemDTO> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDTO> items) {
        this.items = items;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String idCompany) {
        this.companyId = idCompany;
    }

    public CompanyDTO getCompany() {
        return company;
    }

    public void setCompany(CompanyDTO company) {
        this.company = company;
    }

    public OrderPaymentDTO getPayment() {
        return payment;
    }

    public void setPayment(OrderPaymentDTO payment) {
        this.payment = payment;
    }

    public String getAcquirerTrxId() {
        return acquirerTrxId;
    }

    public void setAcquirerTrxId(String idAcquirerTransaction) {
        this.acquirerTrxId = idAcquirerTransaction;
    }

    public EnumOrderStatus getStatus() {
        return status;
    }

    public void setStatus(EnumOrderStatus status) {
        this.status = status;
    }

}