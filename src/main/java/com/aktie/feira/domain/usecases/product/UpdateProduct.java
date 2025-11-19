package com.aktie.feira.domain.usecases.product;

import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.product.ProductDTO;
import com.aktie.feira.domain.entities.ProductBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.ProductMapper;
import com.aktie.feira.domain.repositories.IProductRepository;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class UpdateProduct {

    private final IProductRepository productRepository;

    public UpdateProduct(IProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductDTO execute(CompanyDTO company, String productId, ProductDTO dto) {

        validate(company, productId);

        dto.setCompany(company);

        var query = List.of(new QueryFieldInfoVO("id", UUID.fromString(productId)));
        ProductDTO existingProduct = new FindProuctBy(productRepository).execute(query, false);

        updateProduct(dto, existingProduct);

        ProductBO bo = ProductMapper.toBO(existingProduct);

        var updated = productRepository.merge(bo);

        return ProductMapper.toDTO(updated);
    }

    private void validate(CompanyDTO company, String productId) {

        if (StringUtil.isNullOrEmpty(company.getId())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "ID da Empresa");
        }

        if (StringUtil.isNullOrEmpty(productId)) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "ID do Produto");
        }

    }

    private void updateProduct(ProductDTO dto, ProductDTO product) {
        product.setName(dto.getName());
        product.setMeasurementType(dto.getMeasurementType());
        product.setMeasurementUnit(dto.getMeasurementUnit());
        product.setCategory(dto.getCategory());
        product.setSellingPrice(dto.getSellingPrice());
        product.setCostPrice(dto.getCostPrice());
        product.setImageUrl(dto.getImageUrl());
        product.setDescription(dto.getDescription());
        product.setActive(dto.isActive());
    }
}
