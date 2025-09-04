package com.aktie.feira.domain.usecases.company;

import com.aktie.feira.domain.dtos.acquirer.BankAccountDTO;
import com.aktie.feira.domain.mappers.BankAccountMapper;
import com.aktie.feira.domain.repositories.IBankAccountRepository;

/**
 * @author WSpagnol
 */
public class UpdateBankAccount {
    private final IBankAccountRepository repository;

    public UpdateBankAccount(IBankAccountRepository repository) {
        this.repository = repository;
    }

    public BankAccountDTO execute(BankAccountDTO dto) {
        var bankAccount = repository.findBankAccountById(dto.getId());

        bankAccount.validateInfoUpdate(
                dto.getId(),
                dto.getHolderDocument(),
                dto.getBank(),
                dto.getBranchNumber(),
                dto.getBranchCheckDigit(),
                dto.getAccountNumber(),
                dto.getAccountCheckDigit(),
                dto.getType()
        );

        repository.mergeBankAccount(bankAccount);

        return BankAccountMapper.toDTO(bankAccount);
    }
}
