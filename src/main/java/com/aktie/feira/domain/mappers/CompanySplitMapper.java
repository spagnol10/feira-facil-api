package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.acquirer.AcquirerConfigDTO;
import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.company.CompanySplitDTO;
import com.aktie.feira.domain.entities.CompanyBO;
import com.aktie.feira.domain.entities.CompanySplitBO;
import com.aktie.feira.domain.enums.EnumExpirationTime;

import java.time.LocalDateTime;

public class CompanySplitMapper {

    private CompanySplitMapper() {
    }

    public static CompanySplitBO toBO(AcquirerConfigDTO acquirerConfigDTO) {
        final CompanyBO companyBO = CompanyMapper.toBO(acquirerConfigDTO.getCompany());
        final EnumExpirationTime expirationTime = EnumExpirationTime.parseByKey(acquirerConfigDTO.getCompany().getPlan().getExpirationTime());
        final LocalDateTime calculatedExpirationDate = EnumExpirationTime.calculateExpirationDate(expirationTime);

        return CompanySplitBO.builder()
                .acquirerId(acquirerConfigDTO.getAcquirerId())
                .companyBO(companyBO)
                .percentage(acquirerConfigDTO.getCompany().getPlan().getPercentage())
                .expirationDate(calculatedExpirationDate)
                .build();
    }

    public static CompanySplitDTO toDTO(CompanySplitBO companySplitBO) {
        final CompanySplitDTO companySplitDTO = new CompanySplitDTO();
        final CompanyDTO companyDTO = CompanyMapper.toDTO(companySplitBO.getCompanyBO());

        companySplitDTO.setId(companySplitBO.getId());
        companySplitDTO.setAcquirerId(companySplitBO.getAcquirerId());
        companySplitDTO.setCompanyDTO(companyDTO);
        companySplitDTO.setAcquirerId(companySplitBO.getAcquirerId());
        companySplitDTO.setPercentage(companySplitDTO.getPercentage());
        return companySplitDTO;
    }
}
