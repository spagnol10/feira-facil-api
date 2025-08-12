package com.aktie.feira.domain.usecases.product;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.IProductRepository;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class DisableProduct {

    private final IProductRepository repository;

    public DisableProduct(IProductRepository repository) {
        this.repository = repository;
    }

    public void execute(String id) {

        UUID productId = Utils.getUUIDfromStr(id);
        var query = List.of(new QueryFieldInfoVO("id", productId));

        var productBO = repository.findFirstBy(query);

        if (Objects.isNull(productBO)) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Produto");
        }

        productBO.handleDisable();

        repository.merge(productBO);
    }
    
}
