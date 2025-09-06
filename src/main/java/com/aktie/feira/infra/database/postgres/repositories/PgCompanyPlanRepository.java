package com.aktie.feira.infra.database.postgres.repositories;

import java.util.List;
import java.util.stream.Collectors;

import com.aktie.feira.domain.entities.CompanyPlanBO;
import com.aktie.feira.domain.repositories.ICompanyPlanRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.mappers.PgCompanyPlanMapper;
import com.aktie.feira.infra.database.postgres.model.PgCompanyPlan;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * 
 * @author Wellynton Spagnol
 */
@ApplicationScoped
public class PgCompanyPlanRepository implements ICompanyPlanRepository {

    public List<CompanyPlanBO> findAllBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        var params = Utils.getQueryParams(queryFieldsInfoVO);
        var query = Utils.createHql(queryFieldsInfoVO);

        return ListUtil.stream(PgCompanyPlan.list(query.toString(), params))
                .map(value -> PgCompanyPlanMapper.toDomain(((PgCompanyPlan) value)))
                .collect(Collectors.toList());
    }

    @Override
    public CompanyPlanBO findBy(List<QueryFieldInfoVO> queryFields) {
        return findAllBy(queryFields).stream().findFirst().orElse(null);
    }

}
