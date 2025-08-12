package com.aktie.feira.domain.usecases.user;

import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.IUserRepository;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.util.List;

public class ResetPassword {

    private final IUserRepository userRepository;

    public ResetPassword(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void execute(String phone, String newPassword) {
        var encryptedPhone = Utils.encryptData(StringUtil.onlyNumbers(phone));

        var findUser = userRepository.findFirstBy(List.of(new QueryFieldInfoVO("phone", encryptedPhone)));

        if (findUser == null) {
            throw new AktieException(EnumErrorCode.USUARIO_NAO_ENCONTRADO_FILTROS, "telefone");
        }

        findUser.resetPassword(newPassword);

        userRepository.merge(findUser);
    }
}
