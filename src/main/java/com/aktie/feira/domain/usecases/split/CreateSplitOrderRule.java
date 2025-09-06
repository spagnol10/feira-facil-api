package com.aktie.feira.domain.usecases.split;

import com.aktie.feira.domain.dtos.order.SplitOrderDTO;
import com.aktie.feira.domain.entities.SplitOrderBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.SplitOrderMapper;
import com.aktie.feira.domain.repositories.ISplitOrderRuleRepository;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.infra.utils.exception.AktieException;

public class CreateSplitOrderRule {

    private ISplitOrderRuleRepository splitOrderRuleRepository;

    public CreateSplitOrderRule(ISplitOrderRuleRepository splitOrderRuleRepository) {
        this.splitOrderRuleRepository = splitOrderRuleRepository;
    }

    public SplitOrderDTO execute(SplitOrderDTO splitOrderDTO) {

        validate(splitOrderDTO);

        SplitOrderBO bo = SplitOrderMapper.toBO(splitOrderDTO);

        bo = splitOrderRuleRepository.create(bo);

        return SplitOrderMapper.toDTO(bo);
    }

    private void validate(SplitOrderDTO splitOrderDTO) {

        if (StringUtil.isNullOrEmpty(splitOrderDTO.getCompanyId())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Id da Empresa");
        }
    }
}
