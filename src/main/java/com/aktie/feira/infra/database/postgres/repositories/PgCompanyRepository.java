package com.aktie.feira.infra.database.postgres.repositories;

import com.aktie.feira.domain.entities.*;
import com.aktie.feira.domain.repositories.ICompanyRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.mappers.*;
import com.aktie.feira.infra.database.postgres.model.*;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author WSpagnol
 */
@ApplicationScoped
public class PgCompanyRepository implements ICompanyRepository {

    @Override
    public CompanyBO create(CompanyBO bo) {
        var entity = PgCompanyMapper.toEntity(bo);

        entity.persist();

        return PgCompanyMapper.toDomain(entity);
    }

    @Override
    public List<CompanyBO> findAllBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        var params = Utils.getQueryParams(queryFieldsInfoVO);

        var query = Utils.createHql(queryFieldsInfoVO);

        return ListUtil.stream(PgCompany.list(query.toString(), params))
                .map(value -> PgCompanyMapper.toDomain(((PgCompany) value)))
                .collect(Collectors.toList());
    }

    @Override
    public CompanyBO findFirstBy(List<QueryFieldInfoVO> queryFieldsInfoVO) {
        return ListUtil.first(findAllBy(queryFieldsInfoVO));
    }

    @Override
    public CompanyBO merge(CompanyBO bo) {
        PgCompany entity = PgCompanyMapper.toEntity(bo);

        PgCompany.getEntityManager().merge(entity);

        return PgCompanyMapper.toDomain(entity);
    }

}
