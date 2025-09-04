package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.acquirer.AcquirerConfigDTO;
import com.aktie.feira.domain.entities.AcquirerConfigBO;

/**
 * @author WSpagnol
 */
public class AcquirerConfigMapper {

    public static AcquirerConfigDTO toDTO(AcquirerConfigBO bo) {
        if (bo == null) {
            return null;
        }

        var dto = new AcquirerConfigDTO();

        dto.setId(bo.getId());
        dto.setAcquirerId(bo.getAcquirerId());
        dto.setStatus(bo.getStatus());
        dto.setBankAccount(BankAccountMapper.toDTO(bo.getBankAccount()));
        dto.setTransferConfig(TransferConfigMapper.toDTO(bo.getTransferConfig()));
        dto.setAnticipationConfig(AnticipationConfigMapper.toDTO(bo.getAnticipationConfig()));
        dto.setPoiConfig(PoiConfigMapper.toDTO(bo.getPoiConfig()));
        dto.setCompany(CompanyMapper.toDTO(bo.getCompany()));

        return dto;
    }

    public static AcquirerConfigBO toBO(AcquirerConfigDTO dto) {
        if (dto == null) {
            return null;
        }

        return new AcquirerConfigBO.Builder()
                .withId(dto.getId())
                .withAcquirerId(dto.getAcquirerId())
                .withStatus(dto.getStatus())
                .withBankAccount(BankAccountMapper.toBO(dto.getBankAccount()))
                .withTransferConfig(TransferConfigMapper.toBO(dto.getTransferConfig()))
                .withAnticipationConfig(AnticipationConfigMapper.toBO(dto.getAnticipationConfig()))
                .withPoiConfig(PoiConfigMapper.toBO(dto.getPoiConfig()))
                .withCompany(CompanyMapper.toBO(dto.getCompany()))
                .build();
    }
}
