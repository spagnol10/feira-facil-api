package com.aktie.feira.domain.entities;

import java.time.LocalDateTime;

import com.aktie.feira.domain.dtos.user.AddressDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class AddressBO {

    private UuidVO id;

    private String street;

    private String number;

    private String complement;

    private String neighborhood;

    private String city;

    private String state;

    private String country;

    private String zipCode;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private AddressBO(Builder builder) {
        this.id = builder.id;
        this.street = builder.street;
        this.number = builder.number;
        this.complement = builder.complement;
        this.neighborhood = builder.neighborhood;
        this.city = builder.city;
        this.state = builder.state;
        this.country = builder.country;
        this.zipCode = builder.zipCode;
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;

        validate();
    }

    public void validate() {

        if (StringUtil.isNullOrEmpty(this.street)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Rua");
        }

        if (StringUtil.isNullOrEmpty(this.neighborhood)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Bairro");
        }

        if (StringUtil.isNullOrEmpty(this.city)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Cidade");
        }

        if (StringUtil.isNullOrEmpty(this.state)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Estado");
        }

        if (StringUtil.isNullOrEmpty(this.zipCode)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "CEP");
        }

    }

    public void encryptSensitiveData() {
        this.street = Utils.encryptData(street);
        this.number = Utils.encryptData(number);
        this.neighborhood = Utils.encryptData(neighborhood);
        this.city = Utils.encryptData(city);
        this.state = Utils.encryptData(state);
        this.country = Utils.encryptData(country);
        this.zipCode = Utils.encryptData(zipCode);
        this.complement = Utils.encryptData(complement);
    }

    public void decryptSensitiveData() {
        this.street = Utils.decryptData(street);
        this.number = Utils.decryptData(number);
        this.neighborhood = Utils.decryptData(neighborhood);
        this.city = Utils.decryptData(city);
        this.state = Utils.decryptData(state);
        this.country = Utils.decryptData(country);
        this.zipCode = Utils.decryptData(zipCode);
        this.complement = Utils.decryptData(complement);
    }

    public void update(AddressDTO dto) {

        if (dto == null) {
            return;
        }

        Utils.setIfNotNullOrEmpty(() -> dto.getZipCode(), value -> this.zipCode = value);
        Utils.setIfNotNullOrEmpty(() -> dto.getState(), value -> this.state = value);
        Utils.setIfNotNullOrEmpty(() -> dto.getCity(), value -> this.city = value);
        Utils.setIfNotNullOrEmpty(() -> dto.getNeighborhood(), value -> this.neighborhood = value);
        Utils.setIfNotNullOrEmpty(() -> dto.getStreet(), value -> this.street = value);
        Utils.setIfNotNullOrEmpty(() -> dto.getNumber(), value -> this.number = value);
        Utils.setIfNotNullOrEmpty(() -> dto.getComplement(), value -> this.complement = value);
    }

    public static class Builder {
        private UuidVO id;
        private String street;
        private String number;
        private String complement;
        private String neighborhood;
        private String city;
        private String state;
        private String country;
        private String zipCode;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public Builder withId(UuidVO id) {
            this.id = id;
            return this;
        }

        public Builder withStreet(String street) {
            this.street = street;
            return this;
        }

        public Builder withNumber(String number) {
            this.number = number;
            return this;
        }

        public Builder withComplement(String complement) {
            this.complement = complement;
            return this;
        }

        public Builder withNeighborhood(String neighborhood) {
            this.neighborhood = neighborhood;
            return this;
        }

        public Builder withCity(String city) {
            this.city = city;
            return this;
        }

        public Builder withState(String state) {
            this.state = state;
            return this;
        }

        public Builder withCountry(String country) {
            this.country = country;
            return this;
        }

        public Builder withZipCode(String zipCode) {
            this.zipCode = zipCode;
            return this;
        }

        public Builder withCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder withUpdatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public AddressBO build() {
            return new AddressBO(this);
        }
    }

    public UuidVO getId() {
        return id;
    }

    public String getStreet() {
        return street;
    }

    public String getNumber() {
        return number;
    }

    public String getComplement() {
        return complement;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getCountry() {
        return country;
    }

    public String getZipCode() {
        return zipCode;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}