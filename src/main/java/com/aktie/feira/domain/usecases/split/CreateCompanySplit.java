package com.aktie.feira.domain.usecases.split;

import com.aktie.feira.domain.dtos.acquirer.AcquirerConfigDTO;
import com.aktie.feira.domain.dtos.company.CompanySplitDTO;
import com.aktie.feira.domain.entities.CompanySplitBO;
import com.aktie.feira.domain.mappers.CompanySplitMapper;
import com.aktie.feira.infra.database.postgres.repositories.PgCompanySplitRepository;

public class CreateCompanySplit {

    private final PgCompanySplitRepository pgCompanySplitRepository;

    public CreateCompanySplit(PgCompanySplitRepository pgCompanySplitRepository) {
        this.pgCompanySplitRepository = pgCompanySplitRepository;
    }

    public CompanySplitDTO execute(AcquirerConfigDTO acquirerConfigDTO) {
        final CompanySplitBO companySplitBO = CompanySplitMapper.toBO(acquirerConfigDTO);

        final CompanySplitBO createdCompanySplitBo = pgCompanySplitRepository.create(companySplitBO);

        return CompanySplitMapper.toDTO(createdCompanySplitBo);
    }
}
