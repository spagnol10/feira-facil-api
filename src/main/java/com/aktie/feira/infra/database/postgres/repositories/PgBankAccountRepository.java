package com.aktie.feira.infra.database.postgres.repositories;

import com.aktie.feira.domain.entities.BankAccountBO;
import com.aktie.feira.domain.repositories.IBankAccountRepository;
import com.aktie.feira.infra.database.postgres.mappers.PgBankAccountMapper;
import com.aktie.feira.infra.database.postgres.model.PgBankAccount;
import jakarta.enterprise.context.ApplicationScoped;

/**
 *
 * @author WSpagnol
 */
@ApplicationScoped
public class PgBankAccountRepository implements IBankAccountRepository {

    @Override
    public BankAccountBO mergeBankAccount(BankAccountBO bo) {
        var entity = PgBankAccountMapper.toEntity(bo);

        PgBankAccount.getEntityManager().merge(entity);

        return PgBankAccountMapper.toDomain(entity);
    }

    @Override
    public BankAccountBO createBankAccount(BankAccountBO bo) {
        var entity = PgBankAccountMapper.toEntity(bo);

        entity.persist();

        return PgBankAccountMapper.toDomain(entity);
    }

    @Override
    public BankAccountBO findBankAccountById(Integer id) {
        PgBankAccount entity = PgBankAccount.findById(id);

        return PgBankAccountMapper.toDomain(entity);
    }


}
