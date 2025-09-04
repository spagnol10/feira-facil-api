package com.aktie.feira.domain.dtos.acquirer;

import com.aktie.feira.domain.enums.EnumBankAccountType;

/**
 * @author WSpagnol
 */
public class BankAccountDTO {

    private Integer id;

    private String holderDocument;

    private String bank;

    private String branchNumber;

    private String branchCheckDigit;

    private String accountNumber;

    private String accountCheckDigit;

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
