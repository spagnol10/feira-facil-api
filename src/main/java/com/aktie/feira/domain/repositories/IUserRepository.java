package com.aktie.feira.domain.repositories;

import java.util.List;

import com.aktie.feira.domain.entities.UserBO;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;

/**
 * @author WSpagnol
 */
public interface IUserRepository {

    UserBO create(UserBO bo);

    UserBO findFirstBy(List<QueryFieldInfoVO> queryField);

    UserBO merge(UserBO bo);

    List<UserBO> findAllBy(List<QueryFieldInfoVO> queryField);

}
