package com.aktie.feira.domain.entities;

import java.time.LocalDateTime;

import com.aktie.feira.domain.enums.EnumTransferInterval;

/**
 *
 * @author WSpagnol
 */
public class TransferConfigBO {

    private Integer id;

    private boolean enabled;

    private EnumTransferInterval transferInterval;

    private Integer transferDay;

    private LocalDateTime updatedAt;

    private TransferConfigBO(Builder builder) {
        this.id = builder.id;
        this.enabled = builder.enabled;
        this.transferInterval = builder.transferInterval;
        this.transferDay = builder.transferDay;
        this.updatedAt = builder.updatedAt;
    }

    public Integer getId() {
        return id;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public EnumTransferInterval getTransferInterval() {
        return transferInterval;
    }

    public Integer getTransferDay() {
        return transferDay;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void validateInfoUpdate(Integer id,
            EnumTransferInterval transferInterval,
            Integer transferDay) {

        if (id != null && !id.equals(this.id)) {
            this.id = id;
        }
        if (transferInterval != null && !transferInterval.equals(this.transferInterval)) {
            this.transferInterval = transferInterval;
        }
        if (transferDay != null && !transferDay.equals(this.transferDay)) {
            this.transferDay = transferDay;
        }
    }

    public static class Builder {
        private Integer id;
        private boolean enabled;
        private EnumTransferInterval transferInterval;
        private Integer transferDay;
        private LocalDateTime updatedAt;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withEnabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        public Builder withTransferInterval(EnumTransferInterval transferInterval) {
            this.transferInterval = transferInterval;
            return this;
        }

        public Builder withTransferDay(Integer transferDay) {
            this.transferDay = transferDay;
            return this;
        }

        public Builder withUpdatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public TransferConfigBO build() {
            return new TransferConfigBO(this);
        }
    }

}
