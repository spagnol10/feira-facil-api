package com.aktie.feira.domain.usecases.sales;

import java.util.UUID;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.sales.SalePeriodDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.SalesPeriodMapper;
import com.aktie.feira.domain.repositories.ISalePeriodRepository;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class FindLastSalePeriod {

    private ISalePeriodRepository salePeriodRepository;

    public FindLastSalePeriod(ISalePeriodRepository salePeriodRepository) {
        this.salePeriodRepository = salePeriodRepository;
    }

    public SalePeriodDTO execute(CompanyDTO company) {
        validate(company);

        var sales = salePeriodRepository.findSalesPeriodByCompany(UUID.fromString(company.getId()));

        return SalesPeriodMapper.toDTO(sales);

    }

    private void validate(CompanyDTO company) {

        if (StringUtil.isNullOrEmpty(company.getId())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Id da Empresa");
        }
    }

}
