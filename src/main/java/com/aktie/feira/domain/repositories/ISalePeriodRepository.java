package com.aktie.feira.domain.repositories;

import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.entities.SalePeriodBO;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;

/**
 * @author WSpagnol
 */
public interface ISalePeriodRepository {
    SalePeriodBO create(SalePeriodBO bo);

    SalePeriodBO findSalesPeriodByCompany(UUID id);

    SalePeriodBO merge(SalePeriodBO salePeriod);

    SalePeriodBO findById(List<QueryFieldInfoVO> query);
}
