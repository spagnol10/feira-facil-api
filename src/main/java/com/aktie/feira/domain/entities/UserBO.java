package com.aktie.feira.domain.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumGender;
import com.aktie.feira.domain.enums.EnumRole;
import com.aktie.feira.domain.utils.EnumUtil;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.CreatedAtVO;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class UserBO {

    private UuidVO id;

    private String name;

    private String email;

    private String document;

    private EnumGender gender;

    private EnumRole role;

    private String password;

    private String phone;

    private AddressBO address;

    private LocalDate birthdate;

    private CreatedAtVO createAt;

    private LocalDateTime updateAt;

    private LocalDateTime disabledAt;

    private List<CompanyBO> companies;

    private UserBO(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
        this.document = builder.document;
        this.gender = builder.gender;
        this.role = builder.role;
        this.password = builder.password;
        this.phone = builder.phoneNumber;
        this.address = builder.address;
        this.birthdate = builder.dateOfBirth;
        this.createAt = builder.createAt;
        this.updateAt = builder.updateAt;
        this.disabledAt = builder.disabledAt;
        this.companies = builder.companies;

        this.validate();
    }

    public void encryptSensitiveData() {
        this.name = Utils.encryptData(name);
        this.password = Utils.encryptData(password);
        this.document = Utils.encryptData(document);
        this.email = Utils.encryptData(email);
        this.phone = Utils.encryptData(phone);

        if (this.address != null) {
            this.address.encryptSensitiveData();
        }
    }

    public void decryptSensitiveData() {
        this.name = Utils.decryptData(name);
        this.password = Utils.decryptData(password);
        this.document = Utils.decryptData(document);
        this.email = Utils.decryptData(email);
        this.phone = Utils.decryptData(phone);

        if (this.address != null) {
            this.address.decryptSensitiveData();
        }
    }

    public void update(UserDTO dto) {

        if (dto == null) {
            return;
        }

        Utils.setIfNotNullOrEmpty(() -> dto.getName(), value -> this.name = value);
        Utils.setIfNotNullOrEmpty(() -> dto.getEmail(), value -> this.email = value);
        Utils.setIfNotNullOrEmpty(() -> dto.getPassword(), value -> this.password = value);
        Utils.setIfNotNullOrEmpty(() -> dto.getPhone(), value -> this.phone = value);

        if (dto.getGender() != null
                && EnumUtil.isEquals(dto.getGender(), this.gender)) {
            this.gender = getGender();
        }

        if (dto.getAddress() != null) {
            this.address.update(dto.getAddress());
        }

    }

    public void resetPassword(String password) {

        if (StringUtil.isNullOrEmpty(password)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Senha");
        }

        if (password.length() < 6) {
            throw new AktieException(EnumErrorCode.CAMPO_INVALIDO, "A senha deve ter no mínimo 6 caracteres.");
        }

        var encryptedPassword = Utils.encryptData(password);

        this.password = encryptedPassword;
    }

    public void addCompany(CompanyBO company) {
        if (ListUtil.isNullOrEmpty(this.companies)) {
            this.companies = new ArrayList<>();
        }

        this.companies.add(company);
    }

    public void completeRegister(String document, String email,
            LocalDate dateOfBirth, EnumGender gender, AddressBO addressBO) {
        this.document = document;
        this.email = email;
        this.birthdate = dateOfBirth;
        this.gender = gender;
        this.address = addressBO;
    }

    public void handleDisable() {
        this.disabledAt = LocalDateTime.now();
    }

    public void validate() {

        if (StringUtil.isNullOrEmpty(this.name)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Nome");
        }

        if (StringUtil.isNullOrEmpty(this.phone)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Telefone");
        }

        if (this.role == null) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Perfil");
        }

    }

    public void validateCompleteRegistration() {

        if (StringUtil.isNullOrEmpty(this.phone)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Telefone");
        }

        if (this.gender == null) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Gênero");
        }

        if (this.birthdate == null) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Data nascimento");
        }

        if (this.address == null) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Endereço");
        }

        if (StringUtil.isNullOrEmpty(this.document)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Documento");
        }

    }

    public static UserBO.Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UuidVO id;
        private String name;
        private String email;
        private String document;
        private EnumGender gender;
        private EnumRole role;
        private String password;
        private String phoneNumber;
        private AddressBO address;
        private LocalDate dateOfBirth;
        private CreatedAtVO createAt;
        private LocalDateTime updateAt;
        private LocalDateTime disabledAt;
        private List<CompanyBO> companies;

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

        public Builder withDocument(String document) {
            this.document = document;
            return this;
        }

        public Builder withGender(EnumGender gender) {
            this.gender = gender;
            return this;
        }

        public Builder withRole(EnumRole role) {
            this.role = role;
            return this;
        }

        public Builder withPassword(String password) {
            this.password = password;
            return this;
        }

        public Builder withPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder withAddress(AddressBO address) {
            this.address = address;
            return this;
        }

        public Builder withDateOfBirth(LocalDate dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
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

        public Builder withCompanies(List<CompanyBO> companies) {
            this.companies = companies;
            return this;
        }

        public UserBO build() {
            return new UserBO(this);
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

    public EnumGender getGender() {
        return gender;
    }

    public EnumRole getRole() {
        return role;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public AddressBO getAddress() {
        return address;
    }

    public LocalDate getBirthdate() {
        return birthdate;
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

    public List<CompanyBO> getCompanies() {
        return companies;
    }

    public boolean active() {
        return disabledAt == null;
    }
}