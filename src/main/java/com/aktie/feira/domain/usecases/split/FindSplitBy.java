package com.aktie.feira.domain.usecases.split;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.order.SplitOrderDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.SplitOrderMapper;
import com.aktie.feira.domain.repositories.ISplitOrderRuleRepository;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.infra.utils.exception.AktieException;

public class FindSplitBy {

    private ISplitOrderRuleRepository splitOrderRuleRepository;

    public FindSplitBy(ISplitOrderRuleRepository splitOrderRuleRepository) {
        this.splitOrderRuleRepository = splitOrderRuleRepository;
    }

    public SplitOrderDTO execute(CompanyDTO company) {

        validate(company);

        var bo = splitOrderRuleRepository.findBy(company.getId());

        return SplitOrderMapper.toDTO(bo);
    }

    private void validate(CompanyDTO company) {

        if (StringUtil.isNullOrEmpty(company.getId())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Id da Empresa");
        }
    }
}
