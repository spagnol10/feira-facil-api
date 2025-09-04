package com.aktie.feira.domain.dtos.acquirer;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author WSpagnol
 */
public class AntecipationConfigDTO {

    private Integer id;

    private boolean enabled;

    private Double volumePercentage;

    private List<Byte> days;

    private LocalDateTime updatedAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public Double getVolumePercentage() {
        return volumePercentage;
    }

    public void setVolumePercentage(Double volumePercentage) {
        this.volumePercentage = volumePercentage;
    }

    public List<Byte> getDays() {
        return days;
    }

    public void setDays(List<Byte> days) {
        this.days = days;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}