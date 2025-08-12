package com.aktie.feira.infra.acquirer.pagarme.dto;

import java.util.List;

import jakarta.json.bind.annotation.JsonbProperty;

public class PagarmeOrderDTO {
    
    private List<PagarmeOrderItemDTO> items;

    private PagarmeCustomerDTO customer;

    @JsonbProperty("poi_payment_settings")
    private PagarmePoiPaymentDTO poiPayment;

    private boolean closed;

    public List<PagarmeOrderItemDTO> getItems() {
        return items;
    }

    public void setItems(List<PagarmeOrderItemDTO> items) {
        this.items = items;
    }

    public PagarmeCustomerDTO getCustomer() {
        return customer;
    }

    public void setCustomer(PagarmeCustomerDTO customer) {
        this.customer = customer;
    }

    public PagarmePoiPaymentDTO getPoiPayment() {
        return poiPayment;
    }

    public void setPoiPayment(PagarmePoiPaymentDTO poiPayment) {
        this.poiPayment = poiPayment;
    }

    public boolean isClosed() {
        return closed;
    }

    public void setClosed(boolean closed) {
        this.closed = closed;
    }

}