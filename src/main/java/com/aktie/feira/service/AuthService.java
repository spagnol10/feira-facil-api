package com.aktie.feira.service;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.eclipse.microprofile.jwt.Claims;
import org.jose4j.jwt.JwtClaims;

import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumRole;
import com.aktie.feira.domain.usecases.user.FindUserBy;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.auth.TokenUtils;
import com.aktie.feira.infra.utils.exception.AktieException;
import com.aktie.feira.presenters.dtos.request.LoginDTO;
import com.aktie.feira.presenters.dtos.generic.TokenDTO;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class AuthService extends AbstractService {

    private static Integer DEFAULT_EXPIRATION_TIME = 60;

    public TokenDTO genToken(LoginDTO dto) {

        if (dto == null) {
            throw new AktieException(EnumErrorCode.OBJETO_OBRIGATORIO, "Dados login");
        }

        var formattedPhone = StringUtil.onlyNumbers(dto.phone());

        if (StringUtil.isNullOrEmpty(formattedPhone)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Telefone");
        }

        if (StringUtil.isNullOrEmpty(dto.password())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Password");
        }

        var findUserBy = new FindUserBy(pgUserRepo);
        var query = List.of(new QueryFieldInfoVO("phone", Utils.encryptData(formattedPhone)));

        var user = findUserBy.execute(query, false);

        if (user == null) {
            throw new AktieException(EnumErrorCode.ERRO_LOGIN);
        }

        if (user.getPassword() == null) {
            throw new AktieException(EnumErrorCode.USUARIO_CADASTRADO_SEM_SENHA);
        }

        if (!dto.password().equals(Utils.decryptData(user.getPassword()))) {
            throw new AktieException(EnumErrorCode.ERRO_LOGIN);
        }

        return generateToken(user.getId(), user.getRole());
    }

    public TokenDTO generateToken(String userId, EnumRole... roles) {
        try {
            JwtClaims jwtClaims = new JwtClaims();
            jwtClaims.setIssuer("AKT-FEIRA-API");
            jwtClaims.setJwtId(UUID.randomUUID().toString());
            jwtClaims.setClaim("uuid", userId);
            jwtClaims.setClaim(Claims.preferred_username.name(), "AKT-API");
            jwtClaims.setClaim(Claims.groups.name(), Arrays.asList(roles));
            jwtClaims.setAudience("using-jwt");
            jwtClaims.setExpirationTimeMinutesInTheFuture(DEFAULT_EXPIRATION_TIME);

            return new TokenDTO(TokenUtils.generateTokenString(jwtClaims), DEFAULT_EXPIRATION_TIME);
        } catch (Exception e) {
            throw new AktieException(EnumErrorCode.CAMPO_INVALIDO);
        }
    }

}
