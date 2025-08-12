package com.aktie.feira.domain.entities;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import com.aktie.feira.domain.enums.EnumWeekDay;
import com.aktie.feira.domain.vo.CreatedAtVO;
import com.aktie.feira.domain.vo.UuidVO;

/**
 * @author WSpagnol
 */
public class FairBO {

    private UuidVO id;

    private String name;

    private AddressBO address;

    private String description;

    private List<EnumWeekDay> daysOfWeek;

    private boolean active;

    private boolean validationPerformed;

    private LocalTime startAt;

    private LocalTime endAt;

    private CreatedAtVO createAt;

    private LocalDateTime updateAt;

    private LocalDateTime disabledAt;

    private FairBO(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.address = builder.address;
        this.description = builder.description;
        this.daysOfWeek = builder.daysOfWeek;
        this.active = builder.active;
        this.validationPerformed = builder.validationPerformed;
        this.startAt = builder.startAt;
        this.endAt = builder.endAt;
        this.createAt = builder.createAt;
        this.updateAt = builder.updateAt;
        this.disabledAt = builder.disabledAt;
    }

    public static class Builder {
        private UuidVO id;
        private String name;
        private AddressBO address;
        private String description;
        private List<EnumWeekDay> daysOfWeek;
        private boolean active = false;
        private boolean validationPerformed = false;
        private LocalTime startAt;
        private LocalTime endAt;
        private CreatedAtVO createAt;
        private LocalDateTime updateAt;
        private LocalDateTime disabledAt;

        public Builder withId(UuidVO id) {
            this.id = id;
            return this;
        }

        public Builder withName(String name) {
            this.name = name;
            return this;
        }

        public Builder withAddress(AddressBO address) {
            this.address = address;
            return this;
        }

        public Builder withDescription(String description) {
            this.description = description;
            return this;
        }

        public Builder withDaysOfWeek(List<EnumWeekDay> daysOfWeek) {
            this.daysOfWeek = daysOfWeek;
            return this;
        }

        public Builder withActiveStatus(boolean active) {
            this.active = active;
            return this;
        }

        public Builder withValidationPerformed(boolean validationPerformed) {
            this.validationPerformed = validationPerformed;
            return this;
        }

        public Builder withCreatedAt(CreatedAtVO createAt) {
            this.createAt = createAt;
            return this;
        }

        public Builder withUpdatedAt(LocalDateTime updateAt) {
            this.updateAt = updateAt;
            return this;
        }

        public Builder withDisabledAt(LocalDateTime disabledAt) {
            this.disabledAt = disabledAt;
            return this;
        }

        public Builder withStartAt(LocalTime startAt) {
            this.startAt = startAt;
            return this;
        }

        public Builder withEndAt(LocalTime endAt) {
            this.endAt = endAt;
            return this;
        }

        public FairBO build() {
            return new FairBO(this);
        }
    }

    public UuidVO getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public AddressBO getAddress() {
        return address;
    }

    public String getDescription() {
        return description;
    }

    public List<EnumWeekDay> getDaysOfWeek() {
        return daysOfWeek;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isValidationPerformed() {
        return validationPerformed;
    }

    public CreatedAtVO getCreateAt() {
        return createAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public LocalDateTime getDisabledAt() {
        return disabledAt;
    }

    public LocalTime getStartAt() {
        return startAt;
    }

    public LocalTime getEndAt() {
        return endAt;
    }

    public void updateDetails(String name, AddressBO address, String description, 
        List<EnumWeekDay> daysOfWeek, LocalTime startAt, LocalTime endAt) {
        this.name = name;
        this.address = address;
        this.description = description;
        this.daysOfWeek = daysOfWeek;
        this.startAt = startAt;
        this.endAt = endAt;
        this.updateAt = LocalDateTime.now();
    }

    public void updateStatus(boolean isActive) {
        this.active = isActive;
        this.updateAt = LocalDateTime.now();
    }

    public void validate() {
        this.validationPerformed = true;
        this.updateAt = LocalDateTime.now();
    }

    public void disable() {
        this.active = false;
        this.disabledAt = LocalDateTime.now();
    }
}
