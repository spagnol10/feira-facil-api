package com.aktie.feira.infra.acquirer.pagarme.dto;

public class PagarmeOrderStatusDTO {

    private String status;

    public PagarmeOrderStatusDTO(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
