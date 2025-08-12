package com.aktie.feira.domain.entities;

import com.aktie.feira.domain.enums.EnumPoiEventType;

/**
 * @author WSpagnol
 */
public class PoiEventBO {

    private Integer id;

    private EnumPoiEventType type;

    private String description;

    private AddressBO address;

    private PoiDeviceBO device;

    private PoiEventBO(Builder builder) {
        this.id = builder.id;
        this.type = builder.type;
        this.description = builder.description;
        this.address = builder.address;
        this.device = builder.device;
    }

    public Integer getId() {
        return id;
    }

    public EnumPoiEventType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public AddressBO getAddress() {
        return address;
    }

    public PoiDeviceBO getDevice() {
        return device;
    }

    public static class Builder {
        private Integer id;
        private EnumPoiEventType type;
        private String description;
        private AddressBO address;
        private PoiDeviceBO device;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withType(EnumPoiEventType type) {
            this.type = type;
            return this;
        }

        public Builder withDescription(String description) {
            this.description = description;
            return this;
        }

        public Builder withAddress(AddressBO address) {
            this.address = address;
            return this;
        }

        public Builder withDevice(PoiDeviceBO device) {
            this.device = device;
            return this;
        }

        public PoiEventBO build() {
            return new PoiEventBO(this);
        }
    }
}
