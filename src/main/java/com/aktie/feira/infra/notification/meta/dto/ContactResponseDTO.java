package com.aktie.feira.infra.notification.meta.dto;

import jakarta.json.bind.annotation.JsonbProperty;

public class ContactResponseDTO {

    @JsonbProperty("input")
    private String input;

    @JsonbProperty("wa_id")
    private String waId;

    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }

    public String getWaId() {
        return waId;
    }

    public void setWaId(String waId) {
        this.waId = waId;
    }

}
