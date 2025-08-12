package com.aktie.feira.domain.entities;

import java.util.List;

/**
 * @author WSpagnol
 */
public class PoiConfigBO {

    private Integer id;

    private List<PoiDeviceBO> devices;

    private List<PoiEventBO> events;

    private PoiConfigBO(Builder builder) {
        this.id = builder.id;
        this.devices = builder.devices;
        this.events = builder.events;
    }

    public static class Builder {
        private Integer id;
        private List<PoiDeviceBO> devices;
        private List<PoiEventBO> events;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withDevices(List<PoiDeviceBO> devices) {
            this.devices = devices;
            return this;
        }

        public Builder withEvents(List<PoiEventBO> events) {
            this.events = events;
            return this;
        }

        public PoiConfigBO build() {
            return new PoiConfigBO(this);
        }
    }

    public Integer getId() {
        return id;
    }

    public List<PoiDeviceBO> getDevices() {
        return devices;
    }

    public List<PoiEventBO> getEvents() {
        return events;
    }
}
