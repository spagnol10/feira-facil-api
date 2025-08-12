package com.aktie.feira.infra.acquirer.pagarme.dto;

import java.util.List;

import jakarta.json.bind.annotation.JsonbProperty;

public class PagarmeAutomaticAnticipationSettingsDTO {

    @JsonbProperty("enabled")
    private boolean enabled;

    @JsonbProperty("type")
    private String type;

    private List<Byte> days;

    @JsonbProperty("volume_percentage")
    private String volumePercentage;

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getVolumePercentage() {
        return volumePercentage;
    }

    public void setVolumePercentage(String volumePercentage) {
        this.volumePercentage = volumePercentage;
    }

    public List<Byte> getDays() {
        return days;
    }

    public void setDays(List<Byte> days) {
        this.days = days;
    }

}
