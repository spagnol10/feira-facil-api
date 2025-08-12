package com.aktie.feira.domain.repositories;

import com.aktie.feira.domain.entities.TransferConfigBO;

/**
 *
 * @author WSpagnol
 */
public interface ITransferConfigRepository {

    TransferConfigBO createTransferConfig(TransferConfigBO transferConfigBO);

    TransferConfigBO mergeTransferConfig(TransferConfigBO transferConfigBO);
    
}
