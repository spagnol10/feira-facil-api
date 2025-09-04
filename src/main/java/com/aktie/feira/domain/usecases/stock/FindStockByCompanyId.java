package com.aktie.feira.domain.usecases.stock;

import com.aktie.feira.domain.dtos.stock.StockDTO;
import com.aktie.feira.domain.entities.StockBO;
import com.aktie.feira.domain.mappers.StockMapper;
import com.aktie.feira.domain.repositories.IStockRepository;

/**
 * @author WSpagnol
 */
public class FindStockByCompanyId {

    private final IStockRepository repository;

    public FindStockByCompanyId(IStockRepository repository) {
        this.repository = repository;
    }

    public StockDTO execute(String companyId) {
        StockBO stocks = repository.findStockByCompanyId(companyId);

        if (stocks == null) {
            return new StockDTO();
        }

        return StockMapper.toDTO(stocks);
    }
}
