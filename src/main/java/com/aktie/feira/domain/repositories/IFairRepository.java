package com.aktie.feira.domain.repositories;

import com.aktie.feira.domain.entities.FairBO;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;

import java.util.List;

/**
 * @author WSpagnol
 */
public interface IFairRepository {

    FairBO create(FairBO bo);

    List<FairBO> findAllBy(List<QueryFieldInfoVO> queryFieldInfoVOs);

    FairBO findFirstBy(List<QueryFieldInfoVO> params);

    FairBO merge(FairBO bo);

}
