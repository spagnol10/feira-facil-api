package com.aktie.feira.domain.usecases.company;

import java.util.List;

import com.aktie.feira.domain.dtos.user.AddressDTO;
import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.fair.FairDTO;
import com.aktie.feira.domain.entities.CompanyBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.CompanyMapper;
import com.aktie.feira.domain.repositories.ICompanyRepository;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class UpdateMainInfoCompany {

    private final ICompanyRepository repository;

    public UpdateMainInfoCompany(ICompanyRepository repository) {
        this.repository = repository;
    }

    public CompanyDTO execute(CompanyDTO dto) {
        validateUpdateCompany(dto);

        CompanyBO bo = repository.findFirstBy(List.of(new QueryFieldInfoVO("id", dto.getId())));

        if (bo == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Company");
        }

        var companyUpdated = updateCompany(
                dto.getCompanyName(),
                dto.getTradingName(),
                dto.getEmail(),
                dto.getPhone(),
                dto.getAddress(),
                dto.getFairs());

        CompanyMapper.toBO(companyUpdated);

        var response = repository.merge(bo);

        return CompanyMapper.toDTO(response);
    }

    private CompanyDTO updateCompany(String companyName,
                                     String tradingName,
                                     String email,
                                     String phone,
                                     AddressDTO address,
                                     List<FairDTO> fairs) {
        var company =new CompanyDTO();

        company.setCompanyName(companyName);
        company.setTradingName(tradingName);
        company.setEmail(email);
        company.setPhone(phone);
        company.setAddress(address);
        company.setFairs(fairs);

        return company;
    }

    private void validateUpdateCompany(CompanyDTO dto) {
        if (dto.getDocument() == null || dto.getDocument().isEmpty()) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Document");
        }

        var query = List.of(new QueryFieldInfoVO("document", dto.getDocument()));
        var existingCompany = repository.findFirstBy(query);

        if (existingCompany != null) {
            throw new AktieException(EnumErrorCode.DUPLICIDADE_REGISTRO, "Cnpj da empresa");
        }
    }

}
