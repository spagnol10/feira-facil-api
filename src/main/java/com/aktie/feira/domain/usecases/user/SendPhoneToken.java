package com.aktie.feira.domain.usecases.user;

import java.util.Objects;

import com.aktie.feira.domain.entities.TokenBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumTokenCodeType;
import com.aktie.feira.domain.repositories.ISendPhoneTokenRepository;
import com.aktie.feira.domain.repositories.ITokenRepository;
import com.aktie.feira.domain.repositories.IUserRepository;
import com.aktie.feira.domain.utils.EnumUtil;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.utils.exception.AktieException;

public class SendPhoneToken {

    private final ITokenRepository repository;

    private final IUserRepository userRepo;

    private final ISendPhoneTokenRepository sendPhoneTokenRepo;

    public SendPhoneToken(ITokenRepository repository, IUserRepository userRepo,
            ISendPhoneTokenRepository sendPhoneTokenRepo) {
        this.repository = repository;
        this.userRepo = userRepo;
        this.sendPhoneTokenRepo = sendPhoneTokenRepo;
    }

    public String execute(String phone, EnumTokenCodeType codeType) {

        var isReset = EnumUtil.isEquals(codeType, EnumTokenCodeType.RESET_PASSWORD);

        if (StringUtil.isNullOrEmpty(phone)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Telefone");
        }

        var encryptedPhone = Utils.encryptData(StringUtil.onlyNumbers(phone));

        var user = userRepo.findFirstBy(Utils.toQueryField("phone", encryptedPhone));

        if (isReset && Objects.isNull(user)) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Telefone");
        }

        if (!isReset && Objects.nonNull(user)) {
            throw new AktieException(EnumErrorCode.DUPLICIDADE_REGISTRO, "Número de Telefone");
        }

        var token = TokenBO.builder()
                .withId(new UuidVO(null))
                .withCodeType(codeType)
                .build();

        token.generateToPhone(phone);

        try {
            var msgId = sendPhoneTokenRepo.send(phone, token.getToken());
            
            token.updateExternalId(msgId);
        } catch (Exception e) {
            throw new AktieException(EnumErrorCode.TELEFONE_INVALIDO_CODIGO_NAO_ENVIADO);
        }


        var response = repository.persist(token);

        return response.getToken();
    }
}
