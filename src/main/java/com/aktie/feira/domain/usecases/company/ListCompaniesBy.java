package com.aktie.feira.domain.usecases.company;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.entities.CompanyBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.CompanyMapper;
import com.aktie.feira.domain.repositories.ICompanyRepository;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author WSpagnol
 */
public class ListCompaniesBy {

    private ICompanyRepository repository;

    public ListCompaniesBy(ICompanyRepository repository) {
        this.repository = repository;
    }

    public List<CompanyDTO> execute(List<QueryFieldInfoVO> queryField, boolean handleException) {
        List<CompanyBO> companies = repository.findAllBy(queryField);

        if (companies.isEmpty() && handleException) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Companies");
        }

        return companies.stream()
                .map(CompanyMapper::toDTO)
                .collect(Collectors.toList());
    }
}
