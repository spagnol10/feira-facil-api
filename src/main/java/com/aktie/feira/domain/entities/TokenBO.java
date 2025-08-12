package com.aktie.feira.domain.entities;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.UUID;

import com.aktie.feira.domain.enums.EnumTokenCodeType;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.UuidVO;

/**
 * @author WSpagnol
 */
public class TokenBO {

    private UuidVO id;

    private String token;

    private String email;

    private String phone;

    private EnumTokenCodeType codeType;
    
    private String externalId;
    
    private LocalDateTime expiryDate;

    private TokenBO(Builder builder) {
        this.id = builder.id;
        this.token = builder.token;
        this.email = builder.email;
        this.phone = builder.phone;
        this.externalId = builder.externalId;
        this.codeType = builder.codeType;
        this.expiryDate = builder.expiryDate;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UuidVO id;
        private String token;
        private String email;
        private String phone;
        private String externalId;
        private EnumTokenCodeType codeType;
        private LocalDateTime expiryDate;

        public Builder withId(UuidVO id) {
            this.id = id;
            return this;
        }

        public Builder withToken(String token) {
            this.token = token;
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

        public Builder withExternalId(String externalId) {
            this.externalId = externalId;
            return this;
        }

        public Builder withCodeType(EnumTokenCodeType codeType) {
            this.codeType = codeType;
            return this;
        }

        public Builder withExpiryDate(LocalDateTime expiryDate) {
            this.expiryDate = expiryDate;
            return this;
        }

        public TokenBO build() {
            return new TokenBO(this);
        }
    }

    public boolean isExpired() {
        return expiryDate.isBefore(LocalDateTime.now());
    }

    public UuidVO getId() {
        return id;
    }

    public String getToken() {
        return token;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDateTime getExpiryDate() {
        return expiryDate;
    }

    public String getExternalId() {
        return externalId;
    }
    
    public EnumTokenCodeType getCodeType() {
        return codeType;
    }
    
    public void updateExternalId(String externalId) {
        this.externalId = externalId;
    }

    public void generateToMail(String email) {
        String encryptedEmail = Utils.encryptData(email);
        String token = UUID.randomUUID().toString();
        LocalDateTime expiry = LocalDateTime.now().plusHours(1);

        this.token = token;
        this.email = encryptedEmail;
        this.expiryDate = expiry;
    }

    public void generateToPhone(String phone) {
        String encryptedPhone = Utils.encryptData(phone);
        LocalDateTime expiry = LocalDateTime.now().plusHours(1);

        SecureRandom random = new SecureRandom();

        int randomInt = random.nextInt(1000000);

        String token = String.format("%06d", randomInt);

        this.token = token;
        this.email = encryptedPhone;
        this.expiryDate = expiry;
    }
}
