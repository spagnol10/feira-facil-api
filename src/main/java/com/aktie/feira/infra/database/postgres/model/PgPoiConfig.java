package com.aktie.feira.infra.database.postgres.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_POI_CONFIG")
public class PgPoiConfig extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "POI_CONFIG_ID")
    private List<PgPoiDevice> devices;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "POI_CONFIG_ID")
    private List<PgPoiEvent> events;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public List<PgPoiDevice> getDevices() {
        return devices;
    }

    public void setDevices(List<PgPoiDevice> devices) {
        this.devices = devices;
    }

    public List<PgPoiEvent> getEvents() {
        return events;
    }

    public void setEvents(List<PgPoiEvent> events) {
        this.events = events;
    }
}
