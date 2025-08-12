package com.aktie.feira.domain.repositories;

import java.util.List;

import com.aktie.feira.domain.entities.CompanyPlanBO;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;

public interface ICompanyPlanRepository {

    CompanyPlanBO findBy(List<QueryFieldInfoVO> queryFields);

}
