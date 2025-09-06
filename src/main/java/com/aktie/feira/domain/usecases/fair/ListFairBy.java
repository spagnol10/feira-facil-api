package com.aktie.feira.domain.usecases.fair;

import com.aktie.feira.domain.dtos.fair.FairDTO;
import com.aktie.feira.domain.entities.FairBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.FairMapper;
import com.aktie.feira.domain.repositories.IFairRepository;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author WSpagnol
 */
public class ListFairBy {

    private IFairRepository repository;

    public ListFairBy(IFairRepository repository) {
        this.repository = repository;
    }

    public List<FairDTO> execute(List<QueryFieldInfoVO> queryField, boolean handleException) {
        List<FairBO> fairs = repository.findAllBy(queryField);

        if (fairs.isEmpty() && handleException) {
            throw new AktieException(EnumErrorCode.LISTAGEM_NAO_ENCONTRADA, "Feiras");
        }

        return fairs.stream()
                .map(FairMapper::toDTO)
                .collect(Collectors.toList());
    }

}
