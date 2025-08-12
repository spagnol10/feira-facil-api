package com.aktie.feira.infra.database.postgres.model;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.enums.EnumWeekDay;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_FAIR")
public class PgFair extends BaseEntity {

    @Id
    private UUID id;

    @Column(name = "NAME", nullable = false)
    private String name;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "ADDRESS_ID", nullable = false)
    private PgAddress address;

    @Column(length = 500, nullable = false)
    private String description;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "FF_FAIR_DAYS", joinColumns = @JoinColumn(name = "fair_id"))
    @Column(name = "DAY_OF_WEEK")
    private List<EnumWeekDay> daysOfWeek;

    @Column(name = "ACTIVE", nullable = false)
    private boolean active;
    
    @Column(name = "VALIDATION_PERFORMED", nullable = false)
    private boolean validationPerformed;
    
    @Column(name = "START_AT", nullable = false)
    private LocalTime startAt;
    
    @Column(name = "END_AT", nullable = false)
    private LocalTime endAt;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PgAddress getAddress() {
        return address;
    }

    public void setAddress(PgAddress address) {
        this.address = address;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<EnumWeekDay> getDaysOfWeek() {
        return daysOfWeek;
    }

    public void setDaysOfWeek(List<EnumWeekDay> daysOfWeek) {
        this.daysOfWeek = daysOfWeek;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isValidationPerformed() {
        return validationPerformed;
    }

    public void setValidationPerformed(boolean validationPerformed) {
        this.validationPerformed = validationPerformed;
    }

    public LocalTime getStartAt() {
        return startAt;
    }

    public void setStartAt(LocalTime startAt) {
        this.startAt = startAt;
    }

    public LocalTime getEndAt() {
        return endAt;
    }

    public void setEndAt(LocalTime endAt) {
        this.endAt = endAt;
    }

}
