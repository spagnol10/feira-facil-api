package com.aktie.feira.domain.dtos.acquirer;

import java.util.List;

/**
 * @author WSpagnol
 */
public class PoiConfigDTO {

    private Integer id;

    private List<PoiDeviceDTO> devices;

    private List<PoiEventDTO> events;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public List<PoiDeviceDTO> getDevices() {
        return devices;
    }

    public void setDevices(List<PoiDeviceDTO> devices) {
        this.devices = devices;
    }

    public List<PoiEventDTO> getEvents() {
        return events;
    }

    public void setEvents(List<PoiEventDTO> events) {
        this.events = events;
    }
}