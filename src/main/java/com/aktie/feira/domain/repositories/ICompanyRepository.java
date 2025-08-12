package com.aktie.feira.domain.repositories;

import java.util.List;

import com.aktie.feira.domain.entities.*;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;

/**
 * @author WSpagnol
 */
public interface ICompanyRepository {
    
    CompanyBO create(CompanyBO bo);

    List<CompanyBO> findAllBy(List<QueryFieldInfoVO> id);

    CompanyBO findFirstBy(List<QueryFieldInfoVO> queryFieldsInfoVO);

    CompanyBO merge(CompanyBO bo);
}
