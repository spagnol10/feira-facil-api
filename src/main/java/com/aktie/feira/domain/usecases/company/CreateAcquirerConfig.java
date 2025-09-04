package com.aktie.feira.domain.usecases.company;

import com.aktie.feira.domain.dtos.acquirer.AcquirerConfigDTO;
import com.aktie.feira.domain.entities.AcquirerConfigBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.AcquirerConfigMapper;
import com.aktie.feira.domain.repositories.IAcquirerConfigRepository;
import com.aktie.feira.domain.repositories.ICompanyRepository;
import com.aktie.feira.domain.repositories.external.IAcquirerRecipientClient;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.util.Objects;

/**
 * @author WSpagnol
 */
public class CreateAcquirerConfig {

    private final IAcquirerConfigRepository repository;

    private final ICompanyRepository companyRepo;

    private final IAcquirerRecipientClient acquirerRecipientRepo;

    public CreateAcquirerConfig(IAcquirerConfigRepository repository,
                                ICompanyRepository companyRepository,
                                IAcquirerRecipientClient acquirerRecipientRepo) {
        this.repository = repository;
        this.companyRepo = companyRepository;
        this.acquirerRecipientRepo = acquirerRecipientRepo;
    }

    public AcquirerConfigDTO execute(AcquirerConfigDTO dto, String companyId) {
        final AcquirerConfigBO bo = AcquirerConfigMapper.toBO(dto);

        var companyIdUUID = Utils.getUUIDfromStr(companyId);
        var company = companyRepo.findFirstBy(Utils.toQueryField("id", companyIdUUID));

        if (Objects.isNull(company)) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Empresa");
        }

        bo.defineCompany(company);

        bo.getCompany().decryptSensitiveData();

        validate(bo, dto);

        AcquirerConfigDTO createdDTO = acquirerRecipientRepo.create(AcquirerConfigMapper.toDTO(bo));

        final AcquirerConfigBO createdBO = AcquirerConfigMapper.toBO(createdDTO);
        repository.create(createdBO);

        return createdDTO;
    }

    private void validate(AcquirerConfigBO bo, AcquirerConfigDTO dto) {

        if (Objects.isNull(dto.getBankAccount())) {
            throw new AktieException(EnumErrorCode.ERRO_NEGOCIO, "Dados bancários não informados.");
        }

        if (Objects.isNull(dto.getTransferConfig())) {
            throw new AktieException(EnumErrorCode.ERRO_NEGOCIO, "Configuração de transferência não informada.");
        }

        if (Objects.isNull(dto.getAnticipationConfig())) {
            throw new AktieException(EnumErrorCode.ERRO_NEGOCIO, "Configuração de antecipação não informada.");
        }

        if (!bo.getCompany().getDocument().equals(dto.getBankAccount().getHolderDocument())) {
            throw new AktieException(EnumErrorCode.ERRO_NEGOCIO,
                    "Documento do titular da conta bancária deve ser igual ao documento da empresa.");
        }
    }

}
