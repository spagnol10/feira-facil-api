package com.aktie.feira.infra.acquirer.pagarme.dto;

import jakarta.json.bind.annotation.JsonbProperty;

public class PagarmeSplitRuleDTO {

    private Integer amount;

    @JsonbProperty("recipient_id")
    private String recipientId;

    private String type;

    private PagarmeSplitRuleOptionsDTO options;

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public String getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(String recipientId) {
        this.recipientId = recipientId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public PagarmeSplitRuleOptionsDTO getOptions() {
        return options;
    }

    public void setOptions(PagarmeSplitRuleOptionsDTO options) {
        this.options = options;
    }

}
