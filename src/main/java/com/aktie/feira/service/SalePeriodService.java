package com.aktie.feira.service;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.fair.FairDTO;
import com.aktie.feira.domain.dtos.sales.SalePeriodDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.usecases.company.FindCompanyBy;
import com.aktie.feira.domain.usecases.fair.FindFairBy;
import com.aktie.feira.domain.usecases.sales.CreateSalesPeriod;
import com.aktie.feira.domain.usecases.sales.FindLastSalePeriod;
import com.aktie.feira.domain.usecases.sales.FinishSalePeriod;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class SalePeriodService extends AbstractService {

    @Transactional
    public SalePeriodDTO createSalePeriod(SalePeriodDTO salePeriodDTO) {

        var company = findCompany(salePeriodDTO.getCompanyId());
        var fair = findFair(salePeriodDTO.getFairId());

        salePeriodDTO.setCompany(company);
        salePeriodDTO.setFair(fair);

        return new CreateSalesPeriod(pgSalePeriodRepo).execute(salePeriodDTO);

    }

    @Transactional
    public SalePeriodDTO finishSalePeriod(String companyId) {

        var company = findCompany(companyId);

        return new FinishSalePeriod(pgSalePeriodRepo).execute(company);
    }

    @Transactional
    public SalePeriodDTO getValidSalePeriod(String companyId) {

        var company = findCompany(companyId);

        return new FindLastSalePeriod(pgSalePeriodRepo).execute(company);
    }

    private CompanyDTO findCompany(String companyId) {
        var query = List.of(new QueryFieldInfoVO("id", UUID.fromString(companyId)));

        var company = new FindCompanyBy(pgCompanyRepo).execute(query, true);

        if (company == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Empresa");
        }

        return company;
    }

    private FairDTO findFair(String fairId) {
        var query = List.of(new QueryFieldInfoVO("id", UUID.fromString(fairId)));

        var fair = new FindFairBy(pgFairRepo).execute(query, true);

        if (fair == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Empresa");
        }

        return fair;
    }
}
