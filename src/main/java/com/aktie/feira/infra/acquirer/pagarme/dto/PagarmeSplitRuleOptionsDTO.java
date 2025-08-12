package com.aktie.feira.infra.acquirer.pagarme.dto;

import jakarta.json.bind.annotation.JsonbProperty;

public class PagarmeSplitRuleOptionsDTO {
    
    @JsonbProperty("charge_remainder_fee")
    private boolean chargeBackLiable;
    
    @JsonbProperty("charge_processing_fee")
    private boolean chargeProcessingFee;
    
    @JsonbProperty("liable")
    private boolean chargeRemainderFee;

    public boolean isChargeBackLiable() {
        return chargeBackLiable;
    }

    public void setChargeBackLiable(boolean chargeBackLiable) {
        this.chargeBackLiable = chargeBackLiable;
    }

    public boolean isChargeProcessingFee() {
        return chargeProcessingFee;
    }

    public void setChargeProcessingFee(boolean chargeProcessingFee) {
        this.chargeProcessingFee = chargeProcessingFee;
    }

    public boolean isChargeRemainderFee() {
        return chargeRemainderFee;
    }

    public void setChargeRemainderFee(boolean chargeRemainderFee) {
        this.chargeRemainderFee = chargeRemainderFee;
    }

}
