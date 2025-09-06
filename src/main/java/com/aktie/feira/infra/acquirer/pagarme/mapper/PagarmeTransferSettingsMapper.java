package com.aktie.feira.infra.acquirer.pagarme.mapper;

import com.aktie.feira.domain.dtos.acquirer.TransferConfigDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeTransferSettingsDTO;

public class PagarmeTransferSettingsMapper {

    public static PagarmeTransferSettingsDTO toPagarme(TransferConfigDTO dto) {

        PagarmeTransferSettingsDTO transferSettings = new PagarmeTransferSettingsDTO();
        
        transferSettings.setTransferEnabled(dto.isEnabled());

        if (dto.isEnabled()) {
            transferSettings.setTransferInterval(dto.getTransferInterval().getKey());
            transferSettings.setTransferDay(dto.getTransferDay());
        }
        
        return transferSettings;
    }
}
