package com.aktie.feira.domain.usecases.company;

import java.util.List;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.entities.CompanyBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.CompanyMapper;
import com.aktie.feira.domain.repositories.ICompanyRepository;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class FindCompanyBy {

    private ICompanyRepository repository;

    public FindCompanyBy(ICompanyRepository repository) {
        this.repository = repository;
    }

    public CompanyDTO execute(List<QueryFieldInfoVO> queryField, boolean handleException) {
        CompanyBO bo = repository.findFirstBy(queryField);

        if (bo == null && handleException) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Empresa");
        }

        return CompanyMapper.toDTO(bo);
    }

}
