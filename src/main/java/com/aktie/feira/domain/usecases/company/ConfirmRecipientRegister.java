package com.aktie.feira.domain.usecases.company;

import java.util.List;

import com.aktie.feira.domain.enums.EnumAcquirerStatus;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.IAcquirerConfigRepository;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.infra.utils.exception.AktieException;

public class ConfirmRecipientRegister {

    final IAcquirerConfigRepository acquirerRecipientRepository;

    public ConfirmRecipientRegister(IAcquirerConfigRepository acquirerRecipientRepository) {
        this.acquirerRecipientRepository = acquirerRecipientRepository;
    }

    public void execute(String recipientId, String status) {

        var acquirerConfig = acquirerRecipientRepository.findFirstBy(Utils.toQueryField("acquirerId", recipientId));

        if (acquirerConfig == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "AcquirerConfig");
        }

        var updateStatus = EnumAcquirerStatus.parseByKey(status);

        if (List.of(EnumAcquirerStatus.REGISTRATION, EnumAcquirerStatus.ACTIVE).contains(updateStatus)) {
            acquirerConfig.updateStatus(EnumAcquirerStatus.ACTIVE);
        }

        acquirerRecipientRepository.merge(acquirerConfig);
    }
}
