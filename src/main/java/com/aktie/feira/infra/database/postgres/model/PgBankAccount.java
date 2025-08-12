package com.aktie.feira.infra.database.postgres.model;

import com.aktie.feira.domain.enums.EnumBankAccountType;

import jakarta.persistence.*;

/**
 * @author WSpagnol
 */
@Entity
@Table(name = "FF_BANK_ACCOUNT")
public class PgBankAccount extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "HOLDER_DOCUMENT", nullable = false)
    private String holderDocument;

    @Column(name = "BANK", nullable = false)
    private String bank;

    @Column(name = "BRANCH_NUMBER", nullable = false)
    private String branchNumber;

    @Column(name = "BRANCH_CHECK_DIGIT")
    private String branchCheckDigit;

    @Column(name = "ACCOUNT_NUMBER", nullable = false)
    private String accountNumber;

    @Column(name = "ACCOUNT_CHECK_DIGIT", nullable = false)
    private String accountCheckDigit;

    @Enumerated(EnumType.STRING)
    private EnumBankAccountType type;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getHolderDocument() {
        return holderDocument;
    }

    public void setHolderDocument(String holderDocument) {
        this.holderDocument = holderDocument;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public String getBranchNumber() {
        return branchNumber;
    }

    public void setBranchNumber(String branchNumber) {
        this.branchNumber = branchNumber;
    }

    public String getBranchCheckDigit() {
        return branchCheckDigit;
    }

    public void setBranchCheckDigit(String branchCheckDigit) {
        this.branchCheckDigit = branchCheckDigit;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountCheckDigit() {
        return accountCheckDigit;
    }

    public void setAccountCheckDigit(String accountCheckDigit) {
        this.accountCheckDigit = accountCheckDigit;
    }

    public EnumBankAccountType getType() {
        return type;
    }

    public void setType(EnumBankAccountType type) {
        this.type = type;
    }
}
