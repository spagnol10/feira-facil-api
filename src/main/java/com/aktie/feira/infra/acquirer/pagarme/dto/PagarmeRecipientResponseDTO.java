package com.aktie.feira.infra.acquirer.pagarme.dto;

public class PagarmeRecipientResponseDTO {
    
    private String id;

    private String status;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
