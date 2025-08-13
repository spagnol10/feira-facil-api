package com.aktie.feira.domain.usecases.user;

import com.aktie.feira.domain.dtos.PreRegisterUserDTO;
import com.aktie.feira.domain.dtos.UserDTO;
import com.aktie.feira.domain.entities.UserBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumRole;
import com.aktie.feira.domain.mappers.UserMapper;
import com.aktie.feira.domain.repositories.IUserRepository;
import com.aktie.feira.domain.utils.EnumUtil;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.util.List;

/**
 * @author WSpagnol
 */
public class PreRegisterUser {

    private IUserRepository repository;

    public PreRegisterUser(IUserRepository repository) {
        this.repository = repository;
    }

    public UserDTO execute(PreRegisterUserDTO dto) {

        if (StringUtil.isNullOrEmpty(dto.getPhone())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Telefone");
        }

        var formatedPhone = StringUtil.onlyNumbers(dto.getPhone());

        var encryptedPhone = Utils.encryptData(formatedPhone);

        var findedUser = repository.findFirstBy(Utils.toQueryField("phone", encryptedPhone));

        if (findedUser != null) {
            throw new AktieException(EnumErrorCode.TELEFONE_EM_USO);
        }

        if (dto.getRole() != null && isInvalidAdminRole(dto.getRole())) {
            throw new AktieException(EnumErrorCode.PERFIL_INVALIDO);
        }

        UserBO bo = UserMapper.toBO(dto);

        bo.encryptSensitiveData();

        bo = repository.create(bo);

        return UserMapper.toDTO(bo);
    }

    private boolean isInvalidAdminRole(EnumRole role) {
        return EnumUtil.isEquals(role, EnumRole.ADMIN);
    }

}
