package com.aktie.feira.domain.usecases.user;

import java.util.List;

import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.entities.UserBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.UserMapper;
import com.aktie.feira.domain.repositories.IUserRepository;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class FindUserBy {

    private IUserRepository repository;

    public FindUserBy(IUserRepository repository) {
        this.repository = repository;
    }

    public UserDTO execute(List<QueryFieldInfoVO> queryField, boolean handleException) {
        
        UserBO bo = repository.findFirstBy(queryField);

        if (bo == null && handleException) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Usuário");
        }

        return bo == null ? null : UserMapper.toDTO(bo);
    }

}
