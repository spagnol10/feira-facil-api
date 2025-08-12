package com.aktie.feira.domain.entities;

import com.aktie.feira.domain.enums.EnumBankAccountType;

/**
 * @author WSpagnol
 */
public class BankAccountBO {

    private Integer id;

    private String holderDocument;

    private String bank;

    private String branchNumber;

    private String branchCheckDigit;

    private String accountNumber;

    private String accountCheckDigit;

    private EnumBankAccountType type;

    private BankAccountBO(Builder builder) {
        this.id = builder.id;
        this.holderDocument = builder.holderDocument;
        this.bank = builder.bank;
        this.branchNumber = builder.branchNumber;
        this.branchCheckDigit = builder.branchCheckDigit;
        this.accountNumber = builder.accountNumber;
        this.accountCheckDigit = builder.accountCheckDigit;
        this.type = builder.type;
    }

    public void validateInfoUpdate(
            Integer id,
            String holderDocument,
            String bank,
            String branchNumber,
            String branchCheckDigit,
            String accountNumber,
            String accountCheckDigit,
            EnumBankAccountType type) {

        if (holderDocument != null && !holderDocument.equals(this.holderDocument)) {
            this.holderDocument = holderDocument;
        }
        if (bank != null && !bank.equals(this.bank)) {
            this.bank = bank;
        }
        if (branchNumber != null && !branchNumber.equals(this.branchNumber)) {
            this.branchNumber = branchNumber;
        }
        if (branchCheckDigit != null && !branchCheckDigit.equals(this.branchCheckDigit)) {
            this.branchCheckDigit = branchCheckDigit;
        }
        if (accountNumber != null && !accountNumber.equals(this.accountNumber)) {
            this.accountNumber = accountNumber;
        }
        if (accountCheckDigit != null && !accountCheckDigit.equals(this.accountCheckDigit)) {
            this.accountCheckDigit = accountCheckDigit;
        }
        if (type != null && !type.equals(this.type)) {
            this.type = type;
        }
    }

    public static class Builder {
        private Integer id;
        private String holderDocument;
        private String bank;
        private String branchNumber;
        private String branchCheckDigit;
        private String accountNumber;
        private String accountCheckDigit;
        private EnumBankAccountType type;

        public Builder withId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder withHolderDocument(String holderDocument) {
            this.holderDocument = holderDocument;
            return this;
        }

        public Builder withBank(String bank) {
            this.bank = bank;
            return this;
        }

        public Builder withBranchNumber(String branchNumber) {
            this.branchNumber = branchNumber;
            return this;
        }

        public Builder withBranchCheckDigit(String branchCheckDigit) {
            this.branchCheckDigit = branchCheckDigit;
            return this;
        }

        public Builder withAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
            return this;
        }

        public Builder withAccountCheckDigit(String accountCheckDigit) {
            this.accountCheckDigit = accountCheckDigit;
            return this;
        }

        public Builder withType(EnumBankAccountType type) {
            this.type = type;
            return this;
        }

        public BankAccountBO build() {
            return new BankAccountBO(this);
        }
    }

    public Integer getId() {
        return id;
    }

    public String getHolderDocument() {
        return holderDocument;
    }

    public String getBank() {
        return bank;
    }

    public String getBranchNumber() {
        return branchNumber;
    }

    public String getBranchCheckDigit() {
        return branchCheckDigit;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountCheckDigit() {
        return accountCheckDigit;
    }

    public EnumBankAccountType getType() {
        return type;
    }
}
