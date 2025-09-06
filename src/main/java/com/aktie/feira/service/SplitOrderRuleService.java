package com.aktie.feira.service;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.order.SplitOrderDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.usecases.company.FindCompanyBy;
import com.aktie.feira.domain.usecases.split.CreateSplitOrderRule;
import com.aktie.feira.domain.usecases.split.FindSplitBy;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class SplitOrderRuleService extends AbstractService{

    @Transactional
    public SplitOrderDTO createSplitOrderRule(SplitOrderDTO splitOrderDTO) {

        var company = findCompany(splitOrderDTO.getCompanyId());

        splitOrderDTO.setCompany(company);

        return new CreateSplitOrderRule(pgSplitOrderRuleRepo).execute(splitOrderDTO);
    }

    public SplitOrderDTO findSplitOrderByComapnyId(String companyId) {

        var company = findCompany(companyId);

        return new FindSplitBy(pgSplitOrderRuleRepo).execute(company);
    }

    private CompanyDTO findCompany(String companyId) {
        var query = List.of(new QueryFieldInfoVO("id", UUID.fromString(companyId)));

        var company = new FindCompanyBy(pgCompanyRepo).execute(query, true);

        if (company == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Empresa");
        }

        return company;
    }
}
