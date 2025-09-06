package com.aktie.feira.domain.usecases.sales;

import com.aktie.feira.domain.dtos.sales.SalePeriodDTO;
import com.aktie.feira.domain.entities.SalePeriodBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.SalesPeriodMapper;
import com.aktie.feira.domain.repositories.ISalePeriodRepository;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class CreateSalesPeriod {

    private ISalePeriodRepository salePeriodRepository;

    public CreateSalesPeriod(ISalePeriodRepository salePeriodRepository) {
        this.salePeriodRepository = salePeriodRepository;
    }

    public SalePeriodDTO execute(SalePeriodDTO salePeriodDTO) {

        validate(salePeriodDTO);

        SalePeriodBO bo = SalesPeriodMapper.toBO(salePeriodDTO);

        bo = salePeriodRepository.create(bo);

        return SalesPeriodMapper.toDTO(bo);
    }

    private void validate(SalePeriodDTO salePeriodDTO) {

        if (StringUtil.isNullOrEmpty(salePeriodDTO.getCompanyId())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Id da Empresa");
        }

        if (StringUtil.isNullOrEmpty(salePeriodDTO.getFairId())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Id da Feira");
        }
    }
}
