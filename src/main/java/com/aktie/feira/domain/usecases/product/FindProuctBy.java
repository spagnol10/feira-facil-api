package com.aktie.feira.domain.usecases.product;

import java.util.List;

import com.aktie.feira.domain.dtos.product.ProductDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.ProductMapper;
import com.aktie.feira.domain.repositories.IProductRepository;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class FindProuctBy {

    private IProductRepository repository;

    public FindProuctBy(IProductRepository repository) {
        this.repository = repository;
    }

    public ProductDTO execute(List<QueryFieldInfoVO> queryField, boolean handleException) {
        
        var bo = repository.findFirstBy(queryField);

        if (bo == null && handleException) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Produto");
        }

        return ProductMapper.toDTO(bo);
    }

}
