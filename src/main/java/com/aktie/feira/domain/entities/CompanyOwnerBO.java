package com.aktie.feira.domain.entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.CreatedAtVO;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class CompanyOwnerBO {

    private UuidVO id;

    private String name;

    private String email;

    private String phone;

    private String document;

    private LocalDate birthdate;

    private BigDecimal monthlyIncome;

    private String occupation;

    private AddressBO address;

    private CreatedAtVO createdAt;

    private LocalDateTime updatedAt;

    private LocalDateTime disabledAt;

    private CompanyOwnerBO(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
        this.phone = builder.phone;
        this.document = builder.document;
        this.birthdate = builder.birthdate;
        this.monthlyIncome = builder.monthlyIncome;
        this.occupation = builder.occupation;
        this.address = builder.address;
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
        this.disabledAt = builder.disabledAt;

        validate();
    }

    public static class Builder {
        private UuidVO id;
        private String name;
        private String email;
        private String phone;
        private String document;
        private LocalDate birthdate;
        private BigDecimal monthlyIncome;
        private String occupation;
        private AddressBO address;
        private CreatedAtVO createdAt;
        private LocalDateTime updatedAt;
        private LocalDateTime disabledAt;

        public Builder withId(UuidVO id) {
            this.id = id;
            return this;
        }

        public Builder withName(String name) {
            this.name = name;
            return this;
        }

        public Builder withEmail(String email) {
            this.email = email;
            return this;
        }

        public Builder withPhone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder withDocument(String document) {
            this.document = document;
            return this;
        }

        public Builder withBirthdate(LocalDate birthdate) {
            this.birthdate = birthdate;
            return this;
        }

        public Builder withMonthlyIncome(BigDecimal monthlyIncome) {
            this.monthlyIncome = monthlyIncome;
            return this;
        }

        public Builder withOccupation(String occupation) {
            this.occupation = occupation;
            return this;
        }

        public Builder withAddress(AddressBO address) {
            this.address = address;
            return this;
        }

        public Builder withCreatedAt(CreatedAtVO createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder withUpdatedAt(LocalDateTime updateAt) {
            this.updatedAt = updateAt;
            return this;
        }

        public Builder withDisabledAt(LocalDateTime disabledAt) {
            this.disabledAt = disabledAt;
            return this;
        }

        public CompanyOwnerBO build() {
            return new CompanyOwnerBO(this);
        }
    }

    public void encryptSensitiveData() {
        this.name = Utils.encryptData(name);
        this.document = Utils.encryptData(document);
        this.email = Utils.encryptData(email);
        this.phone = Utils.encryptData(phone);

        if (this.address != null) {
            this.address.encryptSensitiveData();
        }
    }

    public void decryptSensitiveData() {
        this.name = Utils.decryptData(name);
        this.document = Utils.decryptData(document);
        this.email = Utils.decryptData(email);
        this.phone = Utils.decryptData(phone);

        if (this.address != null) {
            this.address.decryptSensitiveData();
        }
    }

    public void validate() {
        if (StringUtil.isNullOrEmpty(document)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Documento do dono da empresa");
        }

        if (StringUtil.isNullOrEmpty(name)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Nome do dono da empresa");
        }

        if (StringUtil.isNullOrEmpty(email)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Email do dono da empresa");
        }

        if (birthdate == null) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Data de nascimento do dono da empresa");
        }

        if (monthlyIncome == null || monthlyIncome.compareTo(BigDecimal.ZERO) < 0) {
            throw new AktieException(EnumErrorCode.VALOR_SUPERIOR_ZERO, "Renda mensal do dono da empresa");
        }

        if (StringUtil.isNullOrEmpty(occupation)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Ocupação do dono da empresa");
        }

        if (address == null) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Endereço do dono da empresa");
        }
    }

    public UuidVO getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDocument() {
        return document;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public BigDecimal getMonthlyIncome() {
        return monthlyIncome;
    }

    public String getOccupation() {
        return occupation;
    }

    public AddressBO getAddress() {
        return address;
    }

    public CreatedAtVO getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public LocalDateTime getDisabledAt() {
        return disabledAt;
    }

}