package com.aktie.feira.infra.acquirer.pagarme.dto;

public class PagarmeNotificationDataDTO {

    private String id;

    private Integer amount;
    
    private PagarmeNotificationDataOrderDTO order;

    private String status;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public PagarmeNotificationDataOrderDTO getOrder() {
        return order;
    }

    public void setOrder(PagarmeNotificationDataOrderDTO order) {
        this.order = order;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
