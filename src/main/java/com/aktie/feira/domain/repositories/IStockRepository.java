package com.aktie.feira.domain.repositories;

import java.util.List;

import com.aktie.feira.domain.entities.StockBO;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;

/**
 * @author WSpagnol
 */
public interface IStockRepository {

    StockBO create(StockBO bo);

    List<StockBO> findAllBy(List<QueryFieldInfoVO> id);

    List<StockBO> findAll();

    StockBO findFirstBy(List<QueryFieldInfoVO> queryFieldsInfoVO);

    StockBO merge(StockBO bo);

    StockBO findStockByCompanyId(String companyId);

}
