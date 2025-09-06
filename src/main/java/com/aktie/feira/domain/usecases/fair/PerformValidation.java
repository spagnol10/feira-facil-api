package com.aktie.feira.domain.usecases.fair;

import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.IFairRepository;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author Wellynton Spagnol
 */
public class PerformValidation {

    private IFairRepository repository;

    public PerformValidation(IFairRepository repository) {
        this.repository = repository;
    }

    public void execute(String fairId) {
        UUID id = UUID.fromString(fairId);
        var bo = repository.findFirstBy(List.of(new QueryFieldInfoVO("id", id)));

        if (bo == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Feira");
        }

        bo.validate();

        repository.merge(bo);
    }

}
