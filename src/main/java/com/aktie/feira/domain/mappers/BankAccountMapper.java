package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.acquirer.BankAccountDTO;
import com.aktie.feira.domain.entities.BankAccountBO;

/**
 * @author WSpagnol
 */
public class BankAccountMapper {
    public static BankAccountDTO toDTO(BankAccountBO bo) {
        var dto = new BankAccountDTO();

        dto.setId(bo.getId());
        dto.setHolderDocument(bo.getHolderDocument());
        dto.setBank(bo.getBank());
        dto.setBranchNumber(bo.getBranchNumber());
        dto.setBranchCheckDigit(bo.getBranchCheckDigit());
        dto.setAccountNumber(bo.getAccountNumber());
        dto.setAccountCheckDigit(bo.getAccountCheckDigit());
        dto.setType(bo.getType());

        return dto;
    }

    public static BankAccountBO toBO(BankAccountDTO dto) {
        return new BankAccountBO.Builder()
                .withId(dto.getId())
                .withHolderDocument(dto.getHolderDocument())
                .withBank(dto.getBank())
                .withBranchNumber(dto.getBranchNumber())
                .withBranchCheckDigit(dto.getBranchCheckDigit())
                .withAccountNumber(dto.getAccountNumber())
                .withAccountCheckDigit(dto.getAccountCheckDigit())
                .withType(dto.getType())
                .build();
    }
}
