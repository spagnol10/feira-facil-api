package com.aktie.feira.infra.acquirer.pagarme.mapper;

import com.aktie.feira.domain.dtos.acquirer.AntecipationConfigDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeAutomaticAnticipationSettingsDTO;

public class PagarmeAutomaticAnticipationSettingsMapper {

    public static PagarmeAutomaticAnticipationSettingsDTO toPagarme(AntecipationConfigDTO dto) {

        PagarmeAutomaticAnticipationSettingsDTO anticipationSettings = new PagarmeAutomaticAnticipationSettingsDTO();
        
        anticipationSettings.setEnabled(dto.isEnabled());

        if (dto.isEnabled()) {
            anticipationSettings.setType("full");
            anticipationSettings.setVolumePercentage(dto.getVolumePercentage().toString());
            anticipationSettings.setDays(dto.getDays());
        }
        
        return anticipationSettings;
    }
}
