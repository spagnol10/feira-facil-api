package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.stock.StockDTO;
import com.aktie.feira.domain.entities.StockBO;

/**
 * @author WSpagnol
 */
public class StockMapper {
    public static StockDTO toDTO(StockBO bo) {
        StockDTO dto = new StockDTO();

        dto.setId(bo.getId());
        dto.setCompanyId(bo.getCompany().getId().getValue().toString());
        dto.setCompany(CompanyMapper.toDTO(bo.getCompany()));

        return dto;
    }

    public static StockBO toBO(StockDTO dto) {
        return new StockBO.Builder()
                .withId(dto.getId())
                .withCompany(CompanyMapper.toBO(dto.getCompany()))
                .build();
    }
}
