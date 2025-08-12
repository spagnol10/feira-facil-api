package com.aktie.feira.infra.notification.meta.dto;

import java.util.List;

import jakarta.json.bind.annotation.JsonbProperty;

public class WhatsAppResponseDTO {

    @JsonbProperty("messaging_product")
    private String messagingProduct;

    private List<ContactResponseDTO> contacts;

    private List<MessageResponseDTO> messages;

    public String getMessagingProduct() {
        return messagingProduct;
    }

    public void setMessagingProduct(String messagingProduct) {
        this.messagingProduct = messagingProduct;
    }

    public List<ContactResponseDTO> getContacts() {
        return contacts;
    }

    public void setContacts(List<ContactResponseDTO> contacts) {
        this.contacts = contacts;
    }

    public List<MessageResponseDTO> getMessages() {
        return messages;
    }

    public void setMessages(List<MessageResponseDTO> messages) {
        this.messages = messages;
    }

}
