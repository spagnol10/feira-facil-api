package com.aktie.feira.domain.entities;

import java.time.LocalDateTime;

import com.aktie.feira.domain.enums.EnumPoiDeviceStatus;

/**
 * @author WSpagnol
 */
public class PoiDeviceBO {

    private Integer id;

    private String serialNumber;

    private String description;

    private EnumPoiDeviceStatus status;

    private LocalDateTime createdAt;

    private PoiDeviceBO(Builder builder) {
        this.id = builder.id;
        this.serialNumber = builder.serialNumber;
        this.description = builder.description;
        this.status = builder.status;
        this.createdAt = builder.createdAt;
    }

    public static class Builder {
        private Integer id;
        private String serialNumber;
        private String description;
        private EnumPoiDeviceStatus status;
        private LocalDateTime createdAt;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withSerialNumber(String serialNumber) {
            this.serialNumber = serialNumber;
            return this;
        }

        public Builder withDescription(String description) {
            this.description = description;
            return this;
        }

        public Builder withStatus(EnumPoiDeviceStatus status) {
            this.status = status;
            return this;
        }

        public Builder withCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public PoiDeviceBO build() {
            return new PoiDeviceBO(this);
        }
    }

    public Integer getId() {
        return id;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public String getDescription() {
        return description;
    }

    public EnumPoiDeviceStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
