package com.aktie.feira.domain.usecases.stock;

import com.aktie.feira.domain.dtos.CompanyDTO;
import com.aktie.feira.domain.dtos.StockDTO;
import com.aktie.feira.domain.entities.StockBO;
import com.aktie.feira.domain.mappers.StockMapper;
import com.aktie.feira.domain.repositories.IStockRepository;

/**
 * @author WSpagnol
 */
public class CreateStock {
    private IStockRepository repository;

    public CreateStock(IStockRepository repository) {
        this.repository = repository;
    }

    public StockDTO execute(CompanyDTO companyDTO) {
        StockDTO dto = new StockDTO();

        dto.setCompany(companyDTO);

        StockBO bo = StockMapper.toBO(dto);

        bo = repository.create(bo);

        return StockMapper.toDTO(bo);
    }
}
