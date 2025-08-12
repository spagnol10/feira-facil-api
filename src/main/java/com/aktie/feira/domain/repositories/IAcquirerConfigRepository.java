package com.aktie.feira.domain.repositories;

import java.util.List;

import com.aktie.feira.domain.entities.AcquirerConfigBO;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;

/**
 * @author WSpagnol
 */
public interface IAcquirerConfigRepository {

    AcquirerConfigBO create(AcquirerConfigBO acquirerConfigBO);

    AcquirerConfigBO merge(AcquirerConfigBO acquirerConfigBO);

    List<AcquirerConfigBO> findAllBy(List<QueryFieldInfoVO> queryFields);

    AcquirerConfigBO findFirstBy(List<QueryFieldInfoVO> queryFields);
    
}
