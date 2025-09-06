package com.aktie.feira.domain.usecases.company;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.CompanyMapper;
import com.aktie.feira.domain.repositories.ICompanyRepository;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class DisableCompany {

    private ICompanyRepository repository;

    public DisableCompany(ICompanyRepository repository) {
        this.repository = repository;
    }

    public CompanyDTO execute(String companyId) {
        UUID id = Utils.getUUIDfromStr(companyId);

        var bo = repository.findFirstBy(List.of(new QueryFieldInfoVO("id", id)));

        if (bo == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Company");
        }

        var company = CompanyMapper.toDTO(bo);
        company.setActive(false);
        company.setDisabledAt(LocalDateTime.now());

        bo = CompanyMapper.toBO(company);

        repository.merge(bo);

        return CompanyMapper.toDTO(bo);
    }
}
