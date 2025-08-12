package com.aktie.feira.domain.repositories;

import com.aktie.feira.domain.entities.SplitOrderBO;

public interface ISplitOrderRuleRepository {

    SplitOrderBO create(SplitOrderBO bo);

    SplitOrderBO findBy(String companyId);

}
