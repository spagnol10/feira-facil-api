package com.aktie.feira.domain.dtos.acquirer;

import com.aktie.feira.domain.dtos.user.AddressDTO;
import com.aktie.feira.domain.enums.EnumPoiEventType;

import java.time.LocalDateTime;

/**
 * @author WSpagnol
 */
public class PoiEventDTO {

    private Integer id;
    
    private EnumPoiEventType type;
    
    private String description;
    
    private AddressDTO address;
    
    private PoiDeviceDTO device;
    
    private LocalDateTime createdAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public EnumPoiEventType getType() {
        return type;
    }

    public void setType(EnumPoiEventType type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public AddressDTO getAddress() {
        return address;
    }

    public void setAddress(AddressDTO address) {
        this.address = address;
    }

    public PoiDeviceDTO getDevice() {
        return device;
    }

    public void setDevice(PoiDeviceDTO device) {
        this.device = device;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}