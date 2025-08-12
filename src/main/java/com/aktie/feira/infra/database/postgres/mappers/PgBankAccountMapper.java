package com.aktie.feira.infra.database.postgres.mappers;

import com.aktie.feira.domain.entities.BankAccountBO;
import com.aktie.feira.infra.database.postgres.model.PgBankAccount;

/**
 * @author WSpagnol
 */
public class PgBankAccountMapper {

    public static PgBankAccount toEntity(BankAccountBO bo) {
        var panache = new PgBankAccount();

        panache.setId(bo.getId());
        panache.setHolderDocument(bo.getHolderDocument());
        panache.setBank(bo.getBank());
        panache.setBranchNumber(bo.getBranchNumber());
        panache.setBranchCheckDigit(bo.getBranchCheckDigit());
        panache.setAccountNumber(bo.getAccountNumber());
        panache.setAccountCheckDigit(bo.getAccountCheckDigit());
        panache.setType(bo.getType());

        return panache;

    }

    public static BankAccountBO toDomain(PgBankAccount entity) {
        return new BankAccountBO.Builder()
                .withId(entity.getId())
                .withHolderDocument(entity.getHolderDocument())
                .withBank(entity.getBank())
                .withBranchNumber(entity.getBranchNumber())
                .withBranchCheckDigit(entity.getBranchCheckDigit())
                .withAccountNumber(entity.getAccountNumber())
                .withAccountCheckDigit(entity.getAccountCheckDigit())
                .withType(entity.getType())
                .build();
    }
}
