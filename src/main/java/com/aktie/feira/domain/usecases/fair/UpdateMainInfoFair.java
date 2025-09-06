package com.aktie.feira.domain.usecases.fair;

import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.dtos.fair.FairDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumWeekDay;
import com.aktie.feira.domain.mappers.AddressMapper;
import com.aktie.feira.domain.mappers.FairMapper;
import com.aktie.feira.domain.repositories.IFairRepository;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class UpdateMainInfoFair {

    private IFairRepository repository;

    public UpdateMainInfoFair(IFairRepository repository) {
        this.repository = repository;
    }

    public FairDTO execute(FairDTO dto) {
        UUID id = UUID.fromString(dto.getId());
        var bo = repository.findFirstBy(List.of(new QueryFieldInfoVO("id", id)));

        if (bo == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Feira");
        }

        validation(dto);

        var address = AddressMapper.toBO(dto.getAddress());
        var weekDays = dto.getDaysOfWeek().stream()
                .map(item -> EnumWeekDay.parseByKey(item))
                .toList();

        bo.updateDetails(
                dto.getName(),
                address,
                dto.getDescription(),
                weekDays,
                dto.getStartAt(),
                dto.getEndAt());

        var response = repository.merge(bo);

        return FairMapper.toDTO(response);
    }

    private void validation(FairDTO dto) {
        if (dto.getName() == null || dto.getName().isEmpty()) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Name");
        }
    }
}
