package com.aktie.feira.domain.usecases.company;

import com.aktie.feira.domain.dtos.acquirer.TransferConfigDTO;
import com.aktie.feira.domain.entities.TransferConfigBO;
import com.aktie.feira.domain.mappers.TransferConfigMapper;
import com.aktie.feira.domain.repositories.ITransferConfigRepository;

/**
 * @author WSpagnol
 */
public class UpdateTransferConfig {

    private ITransferConfigRepository repository;

    public UpdateTransferConfig(ITransferConfigRepository repository) {
        this.repository = repository;
    }

    public TransferConfigDTO execute(TransferConfigDTO dto) {
        TransferConfigBO bo = TransferConfigMapper.toBO(dto);

        bo.validateInfoUpdate(
                dto.getId(),
                dto.getTransferInterval(),
                dto.getTransferDay());

        repository.mergeTransferConfig(bo);

        return TransferConfigMapper.toDTO(bo);
    }

}
