package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.order.SplitOrderDTO;
import com.aktie.feira.domain.entities.SplitOrderBO;

import java.util.stream.Collectors;

public class SplitOrderMapper {

    public static  SplitOrderDTO toDTO(SplitOrderBO bo) {
        var splitOrderRules = bo
                .getRules()
                .stream()
                .map(SplitOrderRulesMapper::toDTO)
                .collect(Collectors.toList());

        SplitOrderDTO dto = new SplitOrderDTO();

        dto.setId(bo.getId());
        dto.setCompany(CompanyMapper.toDTO(bo.getCompany()));
        dto.setRules(splitOrderRules);
        dto.setSoftwareFeePorcentage(bo.getSoftwareFeeProcentage());
        dto.setStartContractDate(bo.getStartContractDate());

        return dto;
    }

    public static SplitOrderBO toBO(SplitOrderDTO dto) {
        var splitOrderRules = dto
                .getRules()
                .stream()
                .map(SplitOrderRulesMapper::toBO)
                .collect(Collectors.toList());

        return new SplitOrderBO.Builder()
                .withId(dto.getId())
                .withCompany(CompanyMapper.toBO(dto.getCompany()))
                .withRules(splitOrderRules)
                .withStartContractDate(dto.getStartContractDate())
                .withSoftwareFeeProcentage(dto.getSoftwareFeePorcentage())
                .build();
    }
}
