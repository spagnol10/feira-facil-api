package com.aktie.feira.domain.usecases.sales;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.sales.SalePeriodDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.SalesPeriodMapper;
import com.aktie.feira.domain.repositories.ISalePeriodRepository;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author WSpagnol
 */
public class FinishSalePeriod {

    private ISalePeriodRepository salePeriodRepository;

    public FinishSalePeriod(ISalePeriodRepository salePeriodRepository) {
        this.salePeriodRepository = salePeriodRepository;
    }

    public SalePeriodDTO execute(CompanyDTO company) {

        validate(company);

        var salePeriod = salePeriodRepository.findSalesPeriodByCompany(UUID.fromString(company.getId()));

        if (salePeriod == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO,"Nenhum período de vendas ativo");
        }

        salePeriod.setEndAt(LocalDateTime.now());

        var response = salePeriodRepository.merge(salePeriod);

        return SalesPeriodMapper.toDTO(response);
    }

    private void validate(CompanyDTO company) {

        if (StringUtil.isNullOrEmpty(company.getId())){
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Id da Empresa");
        }
    }

}
