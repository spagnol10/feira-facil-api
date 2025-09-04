package com.aktie.feira.domain.usecases.company;

import java.util.List;

import com.aktie.feira.domain.dtos.acquirer.AcquirerConfigDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.AcquirerConfigMapper;
import com.aktie.feira.domain.repositories.IAcquirerConfigRepository;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 *
 * @author WSpagnol
 */
public class FindAcquirerConfigBy {
    
    private final IAcquirerConfigRepository repository;

    public FindAcquirerConfigBy(IAcquirerConfigRepository repository) {
        this.repository = repository;
    }

    public AcquirerConfigDTO execute(List<QueryFieldInfoVO> queryFields, boolean handleException) {
        var acquirerConfig = repository.findFirstBy(queryFields);

        if (acquirerConfig == null && handleException) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Configuração de adquirente");
        }

        return AcquirerConfigMapper.toDTO(acquirerConfig);
    }

}