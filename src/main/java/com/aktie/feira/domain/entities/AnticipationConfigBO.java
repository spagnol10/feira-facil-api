package com.aktie.feira.domain.entities;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author WSpagnol
 */
public class AnticipationConfigBO {

    private Integer id;

    private boolean enabled;

    private Double volumePercentage;

    private List<Byte> days;

    private LocalDateTime updatedAt;

    private AnticipationConfigBO(Builder builder) {
        this.id = builder.id;
        this.enabled = builder.enabled;
        this.volumePercentage = builder.volumePercentage;
        this.days = builder.days;
        this.updatedAt = builder.updatedAt;
    }

    public void validateIndoUpdate(Integer id, boolean enabled, Double volumePercentage, List<Byte> days) {
        if (id != null && !id.equals(this.id)) {
            this.id = id;
        }
        
        if (enabled != this.enabled) {
            this.enabled = enabled;
        }

        if (volumePercentage != null && !volumePercentage.equals(this.volumePercentage)) {
            this.volumePercentage = volumePercentage;
        }
        
        if (days != null && !days.equals(this.days)) {
            this.days = days;
        }
    }

    public static class Builder {
        private Integer id;
        private boolean enabled;
        private Double volumePercentage;
        private List<Byte> days;
        private LocalDateTime updatedAt;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withEnabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        public Builder withVolumePercentage(Double volumePercentage) {
            this.volumePercentage = volumePercentage;
            return this;
        }

        public Builder withDays(List<Byte> days) {
            this.days = days;
            return this;
        }

        public Builder withUpdatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public AnticipationConfigBO build() {
            return new AnticipationConfigBO(this);
        }
    }

    public Integer getId() {
        return id;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public Double getVolumePercentage() {
        return volumePercentage;
    }

    public List<Byte> getDays() {
        return days;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
