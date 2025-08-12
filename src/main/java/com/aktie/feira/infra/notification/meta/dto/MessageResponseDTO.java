package com.aktie.feira.infra.notification.meta.dto;

import jakarta.json.bind.annotation.JsonbProperty;

public class MessageResponseDTO {

    private String id;

    @JsonbProperty("message_status")
    private String messageStatus;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMessageStatus() {
        return messageStatus;
    }

    public void setMessageStatus(String messageStatus) {
        this.messageStatus = messageStatus;
    }

}
