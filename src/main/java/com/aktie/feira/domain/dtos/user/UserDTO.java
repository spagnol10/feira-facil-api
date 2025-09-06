package com.aktie.feira.domain.dtos.user;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.aktie.feira.domain.enums.EnumGender;
import com.aktie.feira.domain.enums.EnumRole;

/**
 * @author WSpagnol
 */
public class UserDTO {

    private String id;

    private String name;

    private String email;

    private String document;

    private EnumGender gender;

    private EnumRole role;

    private String password;

    private String phone;

    private boolean active;

    private AddressDTO address;

    private LocalDate birthdate;

    private LocalDateTime createAt;

    private LocalDateTime updateAt;

    private LocalDateTime disabledAt;

    private List<UserCompanyDTO> companies;

    private UserCompanyDTO company;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public EnumGender getGender() {
        return gender;
    }

    public void setGender(EnumGender gender) {
        this.gender = gender;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phoneNumber) {
        this.phone = phoneNumber;
    }

    public AddressDTO getAddress() {
        return address;
    }

    public void setAddress(AddressDTO address) {
        this.address = address;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate dateOfBirth) {
        this.birthdate = dateOfBirth;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }

    public LocalDateTime getDisabledAt() {
        return disabledAt;
    }

    public void setDisabledAt(LocalDateTime disabledAt) {
        this.disabledAt = disabledAt;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean isActive) {
        this.active = isActive;
    }

    public EnumRole getRole() {
        return role;
    }

    public void setRole(EnumRole role) {
        this.role = role;
    }

    public List<UserCompanyDTO> getCompanies() {
        return companies;
    }

    public void setCompanies(List<UserCompanyDTO> companies) {
        this.companies = companies;
    }

    public UserCompanyDTO getCompany() {
        return company;
    }

    public void setCompany(UserCompanyDTO company) {
        this.company = company;
    }

}
