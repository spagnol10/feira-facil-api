package com.aktie.feira.domain.usecases.movement;

import com.aktie.feira.domain.dtos.stock.StockMovementDTO;
import com.aktie.feira.domain.entities.StockMovementBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.StockMovementMapper;
import com.aktie.feira.domain.repositories.IStockMovementRepository;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author WSpagnol
 */
public class ListStockMovements {

    private final IStockMovementRepository repository;

    public ListStockMovements(IStockMovementRepository repository) {
        this.repository = repository;
    }

    public List<StockMovementDTO> execute(List<QueryFieldInfoVO> queryField, boolean handleException) {
        List<StockMovementBO> stockMovements = repository.findAllBy(queryField);


        if (stockMovements.isEmpty() && handleException) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Movements");
        }

        return stockMovements.stream()
                .map(StockMovementMapper::toDTO)
                .collect(Collectors.toList());
    }

}
