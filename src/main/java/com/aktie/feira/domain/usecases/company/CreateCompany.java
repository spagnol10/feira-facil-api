package com.aktie.feira.domain.usecases.company;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.fair.FairDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.CompanyMapper;
import com.aktie.feira.domain.mappers.FairMapper;
import com.aktie.feira.domain.repositories.ICompanyRepository;
import com.aktie.feira.domain.repositories.IFairRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author WSpagnol
 */
public class CreateCompany {

    private final ICompanyRepository repository;

    private final IFairRepository fairRepository;

    public CreateCompany(ICompanyRepository repository, IFairRepository fairRepository) {
        this.repository = repository;
        this.fairRepository = fairRepository;
    }

    public CompanyDTO execute(CompanyDTO dto) {

        validate(dto);

        dto.setFairs(getFairsInfo(dto.getFairsId()));

        var bo = CompanyMapper.toBO(dto);

        bo.encryptSensitiveData();

        bo = repository.create(bo);

        bo.decryptSensitiveData();

        return CompanyMapper.toDTO(bo);
    }

    private List<FairDTO> getFairsInfo(List<String> fairsId) {

        if (fairsId != null && !fairsId.isEmpty()) {
            var uuidList = fairsId.stream()
                    .map(id -> UUID.fromString(id))
                    .collect(Collectors.toList());

            var fairsBO = fairRepository.findAllBy(List.of(new QueryFieldInfoVO("id", uuidList)));

            return fairsBO.stream().map(FairMapper::toDTO).toList();
        }

        throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "feiras");
    }

    private void validate(CompanyDTO dto) {

        if (Objects.isNull(dto)) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Empresa");
        }

        if (ListUtil.isNullOrEmpty(dto.getFairsId())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Feiras");
        }

//        if (Objects.isNull(dto.getPlan())) {
//            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Plano");
//        }
//
//        if (Objects.isNull(dto.getPlan().getType())) {
//            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Tipo do plano");
//        }

        if (dto.isOrganization()) {
            validateCompany(dto);
        } else {
            validateAutonomous(dto);
        }

    }

    private void validateCompany(CompanyDTO dto) {
        if (dto == null || StringUtil.isNullOrEmpty(dto.getDocument())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Documento");
        }

        try {
            var existingCompany = repository.findFirstBy(Utils.toQueryField("document", dto.getDocument()));

            if (existingCompany != null) {
                throw new AktieException(EnumErrorCode.DUPLICIDADE_REGISTRO, "Cnpj da empresa");
            }

        } catch (Exception e) {
            throw new AktieException(EnumErrorCode.DUPLICIDADE_REGISTRO, "Cnpj da empresa");
        }
    }

    private void validateAutonomous(CompanyDTO dto) {
        if (dto == null || dto.getOwner() == null ||
                (StringUtil.isNullOrEmpty(dto.getOwner().getDocument()))) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Documento");
        }

        try {
            var existingOwner = repository
                    .findFirstBy(Utils.toQueryField("owner.document", dto.getOwner().getDocument()));

            if (existingOwner != null) {
                throw new AktieException(EnumErrorCode.DUPLICIDADE_REGISTRO, "Documento dono da empresa");
            }

        } catch (Exception e) {
            throw new AktieException(EnumErrorCode.DUPLICIDADE_REGISTRO, "Documento dono da empresa");
        }
    }

}
