package com.aktie.feira.domain.repositories;

import com.aktie.feira.domain.entities.TokenBO;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;

import java.util.List;

public interface ITokenRepository {

    TokenBO findByToken(List<QueryFieldInfoVO> queryFieldsInfoVO);

    TokenBO persist(TokenBO data);
    
}
