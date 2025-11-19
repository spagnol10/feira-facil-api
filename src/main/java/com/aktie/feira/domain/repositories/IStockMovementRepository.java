package com.aktie.feira.domain.repositories;

import java.util.List;

import com.aktie.feira.domain.dtos.StockMovementViewDTO;
import com.aktie.feira.domain.dtos.utils.PageResultDTO;
import com.aktie.feira.domain.entities.ProductBO;
import com.aktie.feira.domain.entities.StockMovementBO;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;

/**
 * @author WSpagnol
 */
public interface IStockMovementRepository {

    StockMovementBO create(StockMovementBO bo);

    List<StockMovementBO> findAllBy(List<QueryFieldInfoVO> id);
    
    StockMovementBO findFirstBy(List<QueryFieldInfoVO> id);

    List<StockMovementBO> findLastMovBy(List<QueryFieldInfoVO> id);

    PageResultDTO<StockMovementBO> findAllMovementsPaged(List<QueryFieldInfoVO> query);

    List<StockMovementViewDTO> findAllWithDetails(String status);
}
