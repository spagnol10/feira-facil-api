package com.aktie.feira.domain.dtos.acquirer;

import com.aktie.feira.domain.enums.EnumPoiDeviceStatus;

import java.time.LocalDateTime;

/**
 * @author WSpagnol
 */
public class PoiDeviceDTO {

    private Integer id;
    
    private String serialNumber;
    
    private String description;
    
    private EnumPoiDeviceStatus status;
    
    private LocalDateTime createdAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public EnumPoiDeviceStatus getStatus() {
        return status;
    }

    public void setStatus(EnumPoiDeviceStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}