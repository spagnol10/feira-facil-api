package com.aktie.feira.domain.usecases.user;

import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.ITokenRepository;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;
import java.util.List;

public class ValidateToken {

    private final ITokenRepository tokenRepository;

    public ValidateToken(ITokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }

    public void execute(String token) {

        if (StringUtil.isNullOrEmpty(token)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Token");
        }

        var confirmToken = tokenRepository.findByToken(List.of(new QueryFieldInfoVO("token", token)));

        if (confirmToken == null) {
            throw new AktieException(EnumErrorCode.CODIGO_VALIDACAO_INVALIDO);
        }

        if (confirmToken.isExpired()) {
            throw new AktieException(EnumErrorCode.CODIGO_VALIDACAO_EXPIRADO);
        }
    }
}
