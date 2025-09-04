package com.aktie.feira.domain.usecases.stock;

import com.aktie.feira.domain.dtos.stock.StockDTO;
import com.aktie.feira.domain.entities.StockBO;
import com.aktie.feira.domain.mappers.StockMapper;
import com.aktie.feira.domain.repositories.IStockRepository;

import java.util.List;

/**
 * @author WSpagnol
 */
public class ListStock {

    private IStockRepository repository;

    public ListStock(IStockRepository repository) {
        this.repository = repository;
    }

    public StockDTO execute() {
        List<StockBO> stocks = repository.findAll();

        return stocks.get(0) != null ? StockMapper.toDTO(stocks.get(0)) : null;
    }
}
