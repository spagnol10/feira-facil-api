package com.aktie.feira.domain.repositories;

import com.aktie.feira.domain.entities.BankAccountBO;

/**
 *
 * @author WSpagnol
 */
public interface IBankAccountRepository {
    BankAccountBO mergeBankAccount(BankAccountBO bo);

    BankAccountBO createBankAccount(BankAccountBO bo);

    BankAccountBO findBankAccountById(Integer id);
}
