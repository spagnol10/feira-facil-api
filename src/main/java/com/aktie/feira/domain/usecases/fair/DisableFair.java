package com.aktie.feira.domain.usecases.fair;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.dtos.fair.FairDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.FairMapper;
import com.aktie.feira.domain.repositories.IFairRepository;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class DisableFair {

    private IFairRepository repository;

    public DisableFair(IFairRepository repository) {
        this.repository = repository;
    }

    public FairDTO execute(String id) {
        UUID uuid = Utils.getUUIDfromStr(id);

        var bo = repository.findFirstBy(List.of(new QueryFieldInfoVO("id", uuid)));

        if (bo == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Feira");
        }

        var fair = FairMapper.toDTO(bo);
        fair.setActive(false);
        fair.setDisabledAt(LocalDateTime.now());

        bo = FairMapper.toBO(fair);

        repository.merge(bo);

        return FairMapper.toDTO(bo);
    }
}
