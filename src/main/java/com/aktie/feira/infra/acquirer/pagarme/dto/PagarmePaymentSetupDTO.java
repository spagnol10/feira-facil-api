package com.aktie.feira.infra.acquirer.pagarme.dto;

import jakarta.json.bind.annotation.JsonbProperty;

public class PagarmePaymentSetupDTO {
    
    private String type;

    @JsonbProperty("installment_type")
    private String installmentType;

    private Integer installments;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getInstallmentType() {
        return installmentType;
    }

    public void setInstallmentType(String installmentType) {
        this.installmentType = installmentType;
    }

    public Integer getInstallments() {
        return installments;
    }

    public void setInstallments(Integer installment) {
        this.installments = installment;
    }

}
