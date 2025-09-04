package com.aktie.feira.domain.usecases.user;

import java.util.List;

import com.aktie.feira.domain.dtos.user.SimplifiedUserDTO;
import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.UserMapper;
import com.aktie.feira.domain.repositories.IUserRepository;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class SimpleRegisterUser {

    private IUserRepository repository;

    public SimpleRegisterUser(IUserRepository repository) {
        this.repository = repository;
    }

    public UserDTO execute(SimplifiedUserDTO dto) {

        if (StringUtil.isNullOrEmpty(dto.getPhone())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Telefone");
        }

        var formatedPhone = StringUtil.onlyNumbers(dto.getPhone());

        var encryptedPhone = Utils.encryptData(formatedPhone);

        var findUser = repository.findFirstBy(List.of(new QueryFieldInfoVO("phone", encryptedPhone)));

        if (findUser != null) {
            throw new AktieException(EnumErrorCode.TELEFONE_EM_USO);
        }

        var bo = UserMapper.toBO(dto);

        bo.encryptSensitiveData();

        bo = repository.create(bo);

        return UserMapper.toDTO(bo);
    }
}
