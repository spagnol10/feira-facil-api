package com.aktie.feira.domain.usecases.company;

import java.util.Objects;

import com.aktie.feira.domain.entities.CompanyPlanBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumPlanType;
import com.aktie.feira.domain.repositories.ICompanyPlanRepository;
import com.aktie.feira.domain.repositories.ICompanyRepository;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.CreatedAtVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * 
 * @author Wellynton Spagnol
 */
public class AddCompanyPlan {

    private ICompanyRepository companyRepository;

    private ICompanyPlanRepository companyPlanRepo;

    public AddCompanyPlan(ICompanyRepository companyRepository, ICompanyPlanRepository companyPlanRepo) {
        this.companyRepository = companyRepository;
        this.companyPlanRepo = companyPlanRepo;
    }

    public void execute(String companyId, EnumPlanType planType) {

        var basePlan = companyPlanRepo.findBy(Utils.toQueryField("type", planType));

        if (Objects.isNull(basePlan)) {
            throw new AktieException(EnumErrorCode.ERRO_NEGOCIO, "Plano não encontrado!");
        }

        if (StringUtil.isNullOrEmpty(companyId)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "ID da empresa");
        }

        var company = companyRepository.findFirstBy(Utils.toQueryField("id", Utils.getUUIDfromStr(companyId)));

        if (Objects.isNull(company)) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Empresa");
        }

        var companyPlan = CompanyPlanBO.builder()
                .withName(basePlan.getName())
                .withDescription(basePlan.getDescription())
                .withType(basePlan.getType())
                .withStatus(basePlan.getStatus())
                .withExpirationTime(basePlan.getExpirationTime())
                .withPercentage(basePlan.getPercentage())
                .withCreatedAt(new CreatedAtVO(null))
                .build();

        company.updatePlan(companyPlan);

        companyRepository.merge(company);

    }
}
