package com.aktie.feira.domain.repositories.external;

import com.aktie.feira.domain.dtos.acquirer.AcquirerConfigDTO;

public interface IAcquirerRecipientClient {

    AcquirerConfigDTO create(AcquirerConfigDTO dto);

}
