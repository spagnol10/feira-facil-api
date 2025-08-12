package com.aktie.feira.infra.acquirer.pagarme.dto;

import jakarta.json.bind.annotation.JsonbProperty;

public class PagarmeDefaultBankAccountDTO {

    @JsonbProperty("holder_name")
    private String holderName;

    @JsonbProperty("holder_type")
    private String holderType;

    @JsonbProperty("holder_document")
    private String holderDocument;

    private String bank;

    @JsonbProperty("branch_number")
    private String branchNumber;

    @JsonbProperty("account_number")
    private String accountNumber;

    @JsonbProperty("account_check_digit")
    private String accountCheckDigit;
    
    private String type;

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getHolderType() {
        return holderType;
    }

    public void setHolderType(String holderType) {
        this.holderType = holderType;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
