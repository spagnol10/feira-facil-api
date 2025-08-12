package com.aktie.feira.infra.acquirer.pagarme.dto;

public class PagarmeOrderResponseDTO {

    private String id;
    
    private String code;
    
    private int amount;
    
    private String currency;
    
    private boolean closed;

    private PagarmeOrderDTO order;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public boolean isClosed() {
        return closed;
    }

    public void setClosed(boolean closed) {
        this.closed = closed;
    }

    public PagarmeOrderDTO getOrder() {
        return order;
    }

    public void setOrder(PagarmeOrderDTO order) {
        this.order = order;
    }
}
