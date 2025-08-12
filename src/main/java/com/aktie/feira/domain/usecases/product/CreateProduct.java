package com.aktie.feira.domain.usecases.product;

import com.aktie.feira.domain.dtos.CompanyDTO;
import com.aktie.feira.domain.dtos.ProductDTO;
import com.aktie.feira.domain.entities.ProductBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.ProductMapper;
import com.aktie.feira.domain.repositories.IProductRepository;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class CreateProduct {

    private final IProductRepository repository;

    public CreateProduct(IProductRepository repository) {
        this.repository = repository;
    }

    public ProductDTO execute(CompanyDTO company, ProductDTO dto) {

        validate(company);

        if (StringUtil.isNullOrEmpty(dto.getCode())) {
            dto.setCode(generateProductCode());
        }

        dto.setCompany(company);

        ProductBO bo = ProductMapper.toBO(dto);

        bo = repository.create(bo);

        return ProductMapper.toDTO(bo);
    }

    private void validate(CompanyDTO company) {

        if (StringUtil.isNullOrEmpty(company.getId())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Id da empresa");
        }
    }

    public static String generateProductCode() {

        int random = (int) (1000 + Math.random() * 9000);

        return "APL-" + random;
    }

}
