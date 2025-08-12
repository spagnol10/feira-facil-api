package com.aktie.feira.infra.notification.meta.dto;

import jakarta.json.bind.annotation.JsonbProperty;

public class LanguageDTO {

    @JsonbProperty("code")
    private String code;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

}
