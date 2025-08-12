package com.aktie.feira.infra.notification.meta.dto;

import jakarta.json.bind.annotation.JsonbProperty;

public class WhatsAppMessageDTO {
    
    @JsonbProperty("messaging_product")
    private String messagingProduct;

    @JsonbProperty("to")
    private String to;

    @JsonbProperty("type")
    private String type;

    @JsonbProperty("template")
    private TemplateDTO template;

    public String getMessagingProduct() {
        return messagingProduct;
    }

    public void setMessagingProduct(String messagingProduct) {
        this.messagingProduct = messagingProduct;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public TemplateDTO getTemplate() {
        return template;
    }

    public void setTemplate(TemplateDTO template) {
        this.template = template;
    }

}
