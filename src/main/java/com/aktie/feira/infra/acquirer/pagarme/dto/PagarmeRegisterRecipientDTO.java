package com.aktie.feira.infra.acquirer.pagarme.dto;

import jakarta.json.bind.annotation.JsonbProperty;

public class PagarmeRegisterRecipientDTO {

    @JsonbProperty("register_information")
    private PagarmeRegisterInformationDTO information;

    @JsonbProperty("default_bank_account")
    private PagarmeDefaultBankAccountDTO defaultBankAccount;

    @JsonbProperty("transfer_settings")
    private PagarmeTransferSettingsDTO transferSettings;

    @JsonbProperty("automatic_anticipation_settings")
    private PagarmeAutomaticAnticipationSettingsDTO automaticAnticipationSettings;

    public PagarmeRegisterInformationDTO getInformation() {
        return information;
    }

    public void setInformation(PagarmeRegisterInformationDTO information) {
        this.information = information;
    }

    public PagarmeDefaultBankAccountDTO getDefaultBankAccount() {
        return defaultBankAccount;
    }

    public void setDefaultBankAccount(PagarmeDefaultBankAccountDTO defaultBankAccount) {
        this.defaultBankAccount = defaultBankAccount;
    }

    public PagarmeTransferSettingsDTO getTransferSettings() {
        return transferSettings;
    }

    public void setTransferSettings(PagarmeTransferSettingsDTO transferSettings) {
        this.transferSettings = transferSettings;
    }

    public PagarmeAutomaticAnticipationSettingsDTO getAutomaticAnticipationSettings() {
        return automaticAnticipationSettings;
    }

    public void setAutomaticAnticipationSettings(PagarmeAutomaticAnticipationSettingsDTO automaticAnticipationSettings) {
        this.automaticAnticipationSettings = automaticAnticipationSettings;
    }
    
}
