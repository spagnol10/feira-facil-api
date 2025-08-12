package com.aktie.feira.infra.database.postgres.model;

import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_ANTICIPATION_CONFIG")
public class PgAntecipationConfig extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ENABLED", nullable = false)
    private boolean enabled;

    @Column(name = "VOLUME_PERCENTAGE")
    private Double volumePercentage;

    @ElementCollection
    @CollectionTable(name = "ANTICIPATION_DAYS", joinColumns = @JoinColumn(name = "ANTECIPATION_CONFIG_ID"))
    @Column(name = "DAY")
    private List<Byte> days;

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

}
