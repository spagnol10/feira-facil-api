package com.aktie.feira.infra.database.postgres.model;

import com.aktie.feira.domain.enums.EnumTransferInterval;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_TRANSFER_CONFIG")
public class PgTransferConfig extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ENABLED", nullable = false)
    private boolean enabled;

    @Enumerated(EnumType.STRING)
    @Column(name = "TRANSFER_INTERVAL")
    private EnumTransferInterval transferInterval;

    @Column(name = "TRANSFER_DAY")
    private Integer transferDay;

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
}
