package com.aktie.feira.domain.usecases.product;

import com.aktie.feira.domain.dtos.CompanyDTO;
import com.aktie.feira.domain.dtos.ProductDTO;
import com.aktie.feira.domain.entities.ProductBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.ProductMapper;
import com.aktie.feira.domain.repositories.IProductRepository;
import com.aktie.feira.domain.repositories.external.ICdnClient;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.infra.cloudinary.repositories.CloudinaryCdnRepository;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.math.BigDecimal;

/**
 * @author WSpagnol
 */
public class CreateProduct {

    private final IProductRepository repository;

    private final ICdnClient uploadMidia;

    public CreateProduct(IProductRepository repository, ICdnClient uploadMidia) {
        this.repository = repository;
        this.uploadMidia = uploadMidia;
    }

    public ProductDTO execute(CompanyDTO company, ProductDTO dto, String defaultProductImageUrl) {

        validate(company, dto);

        if (StringUtil.isNullOrEmpty(dto.getCode())) {
            dto.setCode(generateProductCode());
        }

        String imageUrl = defaultProductImageUrl;

        if (StringUtil.isNotNullOrEmpty(dto.getImageUrl())) {
            var base64 = dto.getImageUrl();
            imageUrl = uploadMidia.uploadImage(base64, dto.getCode());
        }

        dto.setCompany(company);
        dto.setImageUrl(imageUrl);
        dto.setActive(true);

        ProductBO bo = ProductMapper.toBO(dto);

        bo = repository.create(bo);

        return ProductMapper.toDTO(bo);
    }

    private void validate(CompanyDTO company, ProductDTO dto) {
        if (StringUtil.isNullOrEmpty(company.getId())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Id da empresa");
        }

        if (StringUtil.isNullOrEmpty(dto.getName())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Nome");
        }

        if (dto.getSellingPrice() == null || dto.getSellingPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new AktieException(EnumErrorCode.VALOR_SUPERIOR_ZERO, "Preço de venda");
        }

        if (dto.getCostPrice() == null || dto.getCostPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Preço de custo");
        }

        if (dto.getMeasurementType() == null) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Tipo de medida");
        }

        if (dto.getMeasurementUnit() == null) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Unidade de medida");
        }

        if (dto.getCategory() == null) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Categoria");
        }
    }

    public static String generateProductCode() {

        int random = (int) (1000 + Math.random() * 9000);

        return "APL-" + random;
    }

}
