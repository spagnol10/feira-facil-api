package com.aktie.feira.domain.usecases.user;

import java.util.List;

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
public class UpdateUser {

    private IUserRepository repository;

    public UpdateUser(IUserRepository repository) {
        this.repository = repository;
    }

    public UserDTO execute(UserDTO updateDataDTO, UserDTO currentDTO) {

        var user = UserMapper.toBO(currentDTO);

        if (StringUtil.isNotNullOrEmpty(updateDataDTO.getEmail())
                && !user.getEmail().equals(updateDataDTO.getEmail())) {
            var encryptedEmail = Utils.encryptData(updateDataDTO.getEmail());
            var query = List.of(new QueryFieldInfoVO("email", encryptedEmail));
            var userByEmail = repository.findFirstBy(query);

            if (userByEmail != null) {
                throw new AktieException(EnumErrorCode.DUPLICIDADE_REGISTRO, "E-mail");
            }
        }

        if (StringUtil.isNotNullOrEmpty(updateDataDTO.getPhone())
                && !user.getPhone().equals(updateDataDTO.getPhone())) {
            var formattedPhone = StringUtil.onlyNumbers(updateDataDTO.getPhone());
            var query = List.of(new QueryFieldInfoVO("phone", Utils.encryptData(formattedPhone)));
            var userByPhone = repository.findFirstBy(query);

            if (userByPhone != null) {
                throw new AktieException(EnumErrorCode.DUPLICIDADE_REGISTRO, "Telefone");
            }
        }

        user.decryptSensitiveData();

        user.update(updateDataDTO);

        user.encryptSensitiveData();

        repository.merge(user);

        return UserMapper.toDTO(user);
    }

}