package com.aktie.feira.domain.dtos.acquirer;

import com.aktie.feira.domain.enums.EnumTransferInterval;

import java.time.LocalDateTime;

/**
 * @author WSpagnol
 */
public class TransferConfigDTO {

    private Integer id;
    
    private boolean enabled;
    
    private EnumTransferInterval transferInterval;
    
    private Integer transferDay;
    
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

    public EnumTransferInterval getTransferInterval() {
        return transferInterval;
    }

    public void setTransferInterval(EnumTransferInterval transferInterval) {
        this.transferInterval = transferInterval;
    }

    public Integer getTransferDay() {
        return transferDay;
    }

    public void setTransferDay(Integer transferDay) {
        this.transferDay = transferDay;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}