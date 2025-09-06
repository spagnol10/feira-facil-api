package com.aktie.feira.domain.repositories;

import java.util.List;

import com.aktie.feira.domain.dtos.utils.PageResultDTO;
import com.aktie.feira.domain.entities.ProductBO;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;

public interface IProductRepository {

    ProductBO create(ProductBO bo);

    ProductBO merge(ProductBO bo);
    
    ProductBO findFirstBy(List<QueryFieldInfoVO> query);

    List<ProductBO> findAllBy(List<QueryFieldInfoVO> query);
    
    PageResultDTO<ProductBO> findAllPaged(List<QueryFieldInfoVO> query);

}
