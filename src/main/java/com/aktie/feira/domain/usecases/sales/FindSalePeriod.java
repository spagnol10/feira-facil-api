package com.aktie.feira.domain.usecases.sales;

import com.aktie.feira.domain.dtos.sales.SalePeriodDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.SalesPeriodMapper;
import com.aktie.feira.domain.repositories.ISalePeriodRepository;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.util.List;

public class FindSalePeriod {

    private ISalePeriodRepository salePeriodRepository;

    public FindSalePeriod(ISalePeriodRepository salePeriodRepository) {
        this.salePeriodRepository = salePeriodRepository;
    }

    public SalePeriodDTO execute(List<QueryFieldInfoVO> queryField, boolean handleException) {
        var sales = salePeriodRepository.findById(queryField);

        if (sales == null && handleException) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Sales Period");
        }

        return sales != null ? SalesPeriodMapper.toDTO(sales) : null;

    }
}
