package com.aktie.feira.infra.database.postgres.model;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.enums.EnumGender;
import com.aktie.feira.domain.enums.EnumRole;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_USER")
public class PgUser extends BaseEntity {

    @Id
    private UUID id;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "EMAIL", unique = true)
    private String email;

    @Column(name = "DOCUMENT", unique = true)
    private String document;

    @Enumerated(EnumType.STRING)
    @Column(name = "GENDER")
    private EnumGender gender;

    @Enumerated(EnumType.STRING)
    @Column(name = "ROLE", nullable = false)
    private EnumRole role;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "PHONE", nullable = false)
    private String phone;

    @OneToOne(cascade = CascadeType.ALL)
    private PgAddress address;

    @Column(name = "BIRTH_DATE")
    private LocalDate birthdate;

    @ManyToMany
    @JoinTable(name = "FF_USER_COMPANY", joinColumns = @JoinColumn(name = "USER_ID"), inverseJoinColumns = @JoinColumn(name = "COMPANY_ID"))
    private List<PgCompany> companies;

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

    public EnumRole getRole() {
        return role;
    }

    public void setRole(EnumRole role) {
        this.role = role;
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

    public PgAddress getAddress() {
        return address;
    }

    public void setAddress(PgAddress address) {
        this.address = address;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate dateOfBirth) {
        this.birthdate = dateOfBirth;
    }

    public List<PgCompany> getCompanies() {
        return companies;
    }

    public void setCompanies(List<PgCompany> companies) {
        this.companies = companies;
    }
}
