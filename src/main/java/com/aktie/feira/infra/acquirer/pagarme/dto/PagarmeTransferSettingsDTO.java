package com.aktie.feira.infra.acquirer.pagarme.dto;

import jakarta.json.bind.annotation.JsonbProperty;

public class PagarmeTransferSettingsDTO {

    @JsonbProperty("transfer_enabled")
    private boolean transferEnabled;

    @JsonbProperty("transfer_interval")
    private String transferInterval;

    @JsonbProperty("transfer_day")
    private int transferDay;

    public boolean isTransferEnabled() {
        return transferEnabled;
    }

    public void setTransferEnabled(boolean transferEnabled) {
        this.transferEnabled = transferEnabled;
    }

    public String getTransferInterval() {
        return transferInterval;
    }

    public void setTransferInterval(String transferInterval) {
        this.transferInterval = transferInterval;
    }

    public int getTransferDay() {
        return transferDay;
    }

    public void setTransferDay(int transferDay) {
        this.transferDay = transferDay;
    }
}
