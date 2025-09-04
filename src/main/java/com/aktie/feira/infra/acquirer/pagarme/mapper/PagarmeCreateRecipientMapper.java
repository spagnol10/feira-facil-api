package com.aktie.feira.infra.acquirer.pagarme.mapper;

import java.time.format.DateTimeFormatter;
import java.util.List;

import com.aktie.feira.domain.dtos.acquirer.AcquirerConfigDTO;
import com.aktie.feira.domain.dtos.acquirer.BankAccountDTO;
import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.utils.NumericUtil;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeDefaultBankAccountDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeRegisterInformationDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeRegisterRecipientDTO;

public class PagarmeCreateRecipientMapper {

    public static PagarmeRegisterRecipientDTO toPagarme(AcquirerConfigDTO dto) {
        
        if (dto == null) {
            return null;
        }

        var pgmeRegister = new PagarmeRegisterRecipientDTO();
        var recipient = new PagarmeRegisterInformationDTO();

        CompanyDTO company = dto.getCompany();

        if (company != null) {
            recipient.setTradingName(company.getTradingName());

            if (company.isOrganization()) {
                recipient.setCompanyName(company.getCompanyName());
                recipient.setMainAddress(PagarmeAddress.toDTO(company.getAddress()));
                recipient.setEmail(company.getEmail());
                recipient.setDocument(company.getDocument());
                recipient.setTradingName(company.getTradingName());
                recipient.setAnnualRevenue(NumericUtil.decimalToIntegerValue(company.getAnnualRevenue()));
                recipient.setType("corporation");
                recipient.setPhoneNumbers(List.of(PagarmePhoneMapper.toPagarme(company.getPhone())));

                recipient.setManagingPartners(List.of(PagarmeOwnerMapper.toPagarme(company.getOwner())));
            } else {
                recipient.setMainAddress(PagarmeAddress.toDTO(company.getAddress()));
                recipient.setEmail(company.getOwner().getEmail());
                recipient.setDocument(company.getOwner().getDocument());
                recipient.setPhoneNumbers(List.of(PagarmePhoneMapper.toPagarme(company.getOwner().getPhone())));
                recipient.setName(company.getOwner().getName());
                recipient.setBirthdate(company.getOwner().getBirthdate().format(DateTimeFormatter.ISO_LOCAL_DATE));
                recipient.setMonthlyIncome(NumericUtil.decimalToIntegerValue(company.getOwner().getMonthlyIncome()));
                recipient.setProfessionalOccupation(company.getOwner().getOccupation());

                recipient.setType("individual");
            }

            pgmeRegister.setInformation(recipient);
        }

        BankAccountDTO bankAccount = dto.getBankAccount();

        if (bankAccount != null) {
            PagarmeDefaultBankAccountDTO pagarmeBankAccount = new PagarmeDefaultBankAccountDTO();
            var holderName = company != null ? company.getCompanyName() : recipient.getName();

            pagarmeBankAccount.setHolderName(holderName.length() > 30 ? holderName.substring(0, 30) : holderName);
            pagarmeBankAccount.setHolderDocument(bankAccount.getHolderDocument());
            pagarmeBankAccount.setBank(bankAccount.getBank());
            pagarmeBankAccount.setBranchNumber(bankAccount.getBranchNumber());
            pagarmeBankAccount.setAccountNumber(bankAccount.getAccountNumber());
            pagarmeBankAccount.setAccountCheckDigit(bankAccount.getAccountCheckDigit());
            pagarmeBankAccount.setHolderType(recipient.getType().equals("corporation") ? "company" : "individual");
            pagarmeBankAccount.setType(bankAccount.getType().getKey());

            pgmeRegister.setDefaultBankAccount(pagarmeBankAccount);
        }

        var transferConfig = PagarmeTransferSettingsMapper.toPagarme(dto.getTransferConfig());

        pgmeRegister.setTransferSettings(transferConfig);

        var anticipationConfig = PagarmeAutomaticAnticipationSettingsMapper.toPagarme(dto.getAnticipationConfig());

        pgmeRegister.setAutomaticAnticipationSettings(anticipationConfig);

        return pgmeRegister;
    }

}
