package com.aktie.feira.domain.usecases.fair;

import com.aktie.feira.domain.dtos.fair.FairDTO;
import com.aktie.feira.domain.entities.FairBO;
import com.aktie.feira.domain.mappers.FairMapper;
import com.aktie.feira.domain.repositories.IFairRepository;

/**
 * @author WSpagnol
 */
public class CreateFair {

    private IFairRepository repository;

    public CreateFair(IFairRepository repository) {
        this.repository = repository;
    }

    public FairDTO execute(FairDTO dto) {
        FairBO bo = FairMapper.toBO(dto);

        bo = repository.create(bo);

        return FairMapper.toDTO(bo);
    }

}
