package com.aktie.feira.domain.mappers;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.user.UserCompanyDTO;
import com.aktie.feira.domain.entities.CompanyBO;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.vo.UuidVO;

/**
 * @author WSpagnol
 */
public class CompanyMapper {

    public static CompanyDTO toDTO(CompanyBO bo) {
        CompanyDTO dto = new CompanyDTO();

        var fairs = ListUtil.stream(bo.getFairs())
                .map(FairMapper::toDTO)
                .collect(Collectors.toList());
        var plan = Objects.nonNull(bo.getCurrentPlan())
                ? CompanyPlanMapper.toDTO(bo.getCurrentPlan())
                : null;

        dto.setId(bo.getId().getValue().toString());
        dto.setCompanyName(bo.getCompanyName());
        dto.setTradingName(bo.getTradingName());
        dto.setPhone(bo.getPhone());
        dto.setEmail(bo.getEmail());
        dto.setAnnualRevenue(bo.getAnnualRevenue());
        dto.setDocument(bo.getDocument());
        dto.setAddress(AddressMapper.toDTO(bo.getAddress()));
        dto.setFairs(fairs);
        dto.setOwner(CompanyOwnerMapper.toDTO(bo.getOwner()));
        dto.setHasAcquirerConfig(bo.getAquirerConfig() != null);
        dto.setActive(bo.isActive());
        dto.setDisabledAt(bo.getDisabledAt());
        dto.setOrganization(bo.isOrganization());
        dto.setPlan(plan);

        return dto;
    }

    public static UserCompanyDTO toUserCompanyDTO(CompanyBO bo) {
        UserCompanyDTO dto = new UserCompanyDTO();

        dto.setId(bo.getId().getValue().toString());
        dto.setDocument(bo.getDocument());
        dto.setName(bo.getTradingName());

        return dto;
    }

    public static CompanyBO toBO(CompanyDTO dto) {

        if (dto == null) {
            return null;
        }

        var fairs = ListUtil.stream(dto.getFairs())
                .map(FairMapper::toBO)
                .collect(Collectors.toList());
        var plan = Objects.nonNull(dto.getPlan()) && Objects.nonNull(dto.getPlan().getId())
                ? CompanyPlanMapper.toBO(dto.getPlan())
                : null;

        return new CompanyBO.Builder()
                .withId(new UuidVO(dto.getId()))
                .withCompanyName(dto.getCompanyName())
                .withTradingName(dto.getTradingName())
                .withPhone(dto.getPhone())
                .withEmail(dto.getEmail())
                .withAnnualRevenue(dto.getAnnualRevenue())
                .withDocument(dto.getDocument())
                .withAddress(AddressMapper.toBO(dto.getAddress()))
                .withOwner(CompanyOwnerMapper.toBO(dto.getOwner()))
                .withFairs(fairs)
                .withActive(dto.isActive())
                .withOrganization(dto.isOrganization())
                .withDisabledAt(dto.getDisabledAt())
                .withAquirerConfig(AcquirerConfigMapper.toBO(dto.getAcquirerConfig()))
                .withPlans(Objects.nonNull(plan) ? List.of(plan) : null)
                .build();
    }
}