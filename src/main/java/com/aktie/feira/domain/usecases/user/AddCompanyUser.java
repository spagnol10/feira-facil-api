package com.aktie.feira.domain.usecases.user;

import java.util.List;
import java.util.Objects;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.CompanyMapper;
import com.aktie.feira.domain.repositories.IUserRepository;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * 
 * @author Wellynton Spagnol
 */
public class AddCompanyUser {

    private IUserRepository repository;

    public AddCompanyUser(IUserRepository repository) {
        this.repository = repository;
    }

    public void execute(CompanyDTO companyDTO, String userId) {

        var uuid = Utils.getUUIDfromStr(userId);

        var user = repository.findFirstBy(List.of(new QueryFieldInfoVO("id", uuid)));

        if (Objects.isNull(user)) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "usuário");
        }

        var companyBO = CompanyMapper.toBO(companyDTO);

        user.addCompany(companyBO);

        repository.merge(user);
    }
}
