package com.aktie.feira.domain.dtos.order;

import java.math.BigDecimal;

public class SlitOrderRulesDTO {

    private Integer id;

    private BigDecimal amount;

    private boolean processingFee;

    private boolean remainderFee;

    private boolean chageBackLiable;

    private String acquirerRecipientId;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public boolean isProcessingFee() {
        return processingFee;
    }

    public void setProcessingFee(boolean processingFee) {
        this.processingFee = processingFee;
    }

    public boolean isRemainderFee() {
        return remainderFee;
    }

    public void setRemainderFee(boolean remainderFee) {
        this.remainderFee = remainderFee;
    }

    public boolean isChageBackLiable() {
        return chageBackLiable;
    }

    public void setChageBackLiable(boolean chageBackLiable) {
        this.chageBackLiable = chageBackLiable;
    }

    public String getAcquirerRecipientId() {
        return acquirerRecipientId;
    }

    public void setAcquirerRecipientId(String acquirerRecipientId) {
        this.acquirerRecipientId = acquirerRecipientId;
    }

}
