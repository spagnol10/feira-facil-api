package com.aktie.feira.domain.usecases.user;

import com.aktie.feira.domain.dtos.user.CompleteRegisterUserDTO;
import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.AddressMapper;
import com.aktie.feira.domain.mappers.UserMapper;
import com.aktie.feira.domain.repositories.IUserRepository;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class CompleteRegisterUser {

    private final IUserRepository repository;

    public CompleteRegisterUser(IUserRepository repository) {
        this.repository = repository;
    }

    public UserDTO execute(CompleteRegisterUserDTO dto, UserDTO userDTO) {

        validateDocument(dto.getDocument());

        validateEmail(dto.getEmail());

        var userBO = UserMapper.toBO(userDTO);
        var addressBO = AddressMapper.toBO(dto.getAddress());

        userBO.decryptSensitiveData();

        userBO.completeRegister(dto.getDocument(), dto.getEmail(),
                dto.getBirthdate(), dto.getGender(), addressBO);

        userBO.validateCompleteRegistration();

        userBO.encryptSensitiveData();

        userBO = repository.merge(userBO);

        return UserMapper.toDTO(userBO);
    }

    public void validateDocument(String document) {

        if (StringUtil.isNullOrEmpty(document)) {
            throw new AktieException(EnumErrorCode.CAMPO_INVALIDO, "Documento");
        }

        try {
            var userByDoc = repository.findFirstBy(Utils.toQueryField("document", Utils.encryptData(document)));

            if (userByDoc != null) {
                throw new AktieException(EnumErrorCode.CAMPO_INVALIDO, "Documento");
            }

            return;
        } catch (Exception ex) {
            throw new AktieException(EnumErrorCode.CAMPO_INVALIDO, "Documento");
        }
    }

    public void validateEmail(String email) {

        if (StringUtil.isNullOrEmpty(email)) {
            throw new AktieException(EnumErrorCode.CAMPO_INVALIDO, "E-mail");
        }

        try {
            var userByEmail = repository.findFirstBy(Utils.toQueryField("email", Utils.encryptData(email)));

            if (userByEmail != null) {
                throw new AktieException(EnumErrorCode.DUPLICIDADE_REGISTRO, "E-mail");
            }

        } catch (AktieException e) {
            throw e;
        } catch (Exception ex) {
            throw new AktieException(EnumErrorCode.CAMPO_INVALIDO, "E-mail");
        }

    }

}
