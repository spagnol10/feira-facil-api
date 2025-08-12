package com.aktie.feira.infra.database.postgres.model;

import com.aktie.feira.domain.enums.EnumPoiEventType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_POI_EVENT")
public class PgPoiEvent extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "EVENT_TYPE", nullable = false)
    private EnumPoiEventType type;

    @Column(name = "DESCRIPTION")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ADDRESS_ID")
    private PgAddress address;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DEVICE_ID")
    private PgPoiDevice device;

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

    public PgAddress getAddress() {
        return address;
    }

    public void setAddress(PgAddress address) {
        this.address = address;
    }

    public PgPoiDevice getDevice() {
        return device;
    }

    public void setDevice(PgPoiDevice device) {
        this.device = device;
    }

}
