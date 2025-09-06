package com.aktie.feira.domain.usecases.fair;

import com.aktie.feira.domain.dtos.fair.FairDTO;
import com.aktie.feira.domain.entities.FairBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.FairMapper;
import com.aktie.feira.domain.repositories.IFairRepository;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.util.List;

/**
 * @author WSpagnol
 */
public class FindFairBy {

    private IFairRepository repository;

    public FindFairBy(IFairRepository repository) {
        this.repository = repository;
    }

    public FairDTO execute(List<QueryFieldInfoVO> queryField, boolean handleException) {
        FairBO bo = repository.findFirstBy(queryField);

        if (bo == null && handleException) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Feira");
        }

        return FairMapper.toDTO(bo);
    }

}
