package com.aktie.feira.infra.database.postgres.model;

import java.time.LocalDateTime;
import java.util.UUID;

import com.aktie.feira.domain.enums.EnumTokenCodeType;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "FF_CONFIRMATION_TOKEN")
public class PgConfirmToken extends PanacheEntityBase {

    @Id
    private UUID id;

    @Column(name = "TOKEN", nullable = false)
    private String token;

    @Column(name = "EMAIL", nullable = false)
    private String email;

    @Column(name = "EXTERNAL_ID")
    private String externalId;

    @Enumerated(EnumType.STRING)
    @Column(name = "CODE_TYPE", nullable = false)
    private EnumTokenCodeType codeType;

    @Column(name = "EXPIRY_DATE", nullable = false)
    private LocalDateTime expiryDate;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDateTime expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public EnumTokenCodeType getCodeType() {
        return codeType;
    }

    public void setCodeType(EnumTokenCodeType codeType) {
        this.codeType = codeType;
    }

}
