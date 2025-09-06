package com.aktie.feira.domain.usecases.company;

import com.aktie.feira.domain.dtos.acquirer.AcquirerConfigDTO;
import com.aktie.feira.domain.entities.AcquirerConfigBO;
import com.aktie.feira.domain.mappers.AcquirerConfigMapper;
import com.aktie.feira.domain.repositories.IAcquirerConfigRepository;

/**
 *
 * @author WSpagnol
 */
public class UpdateAcquirerConfig {

    private IAcquirerConfigRepository repository;

    public UpdateAcquirerConfig(IAcquirerConfigRepository repository) {
        this.repository = repository;
    }

    public AcquirerConfigDTO execute(AcquirerConfigDTO acquirerConfigOld, AcquirerConfigDTO acquirerConfigNew) {
        updateAcquirerConfig(acquirerConfigOld, acquirerConfigNew);

        AcquirerConfigBO bo = AcquirerConfigMapper.toBO(acquirerConfigNew);

        repository.merge(bo);

        return AcquirerConfigMapper.toDTO(bo);
    }

    private void updateAcquirerConfig(AcquirerConfigDTO acquirerConfigOld, AcquirerConfigDTO acquirerConfigNew) {
        if (acquirerConfigNew.getId() == null) {
            acquirerConfigNew.setId(acquirerConfigOld.getId());
        }
        if (acquirerConfigNew.getBankAccount() == null) {
            acquirerConfigNew.setBankAccount(acquirerConfigOld.getBankAccount());
        }
        if (acquirerConfigNew.getTransferConfig() == null) {
            acquirerConfigNew.setTransferConfig(acquirerConfigOld.getTransferConfig());
        }
        if (acquirerConfigNew.getAnticipationConfig() == null) {
            acquirerConfigNew.setAnticipationConfig(acquirerConfigOld.getAnticipationConfig());
        }
    }

}
