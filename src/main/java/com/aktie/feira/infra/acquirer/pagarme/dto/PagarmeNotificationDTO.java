package com.aktie.feira.infra.acquirer.pagarme.dto;

public class PagarmeNotificationDTO {
    
    private PagarmeNotificationDataDTO data;

    private String type;

    public PagarmeNotificationDataDTO getData() {
        return data;
    }

    public void setData(PagarmeNotificationDataDTO data) {
        this.data = data;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}
