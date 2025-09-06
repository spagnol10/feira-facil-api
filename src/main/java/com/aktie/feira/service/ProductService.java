package com.aktie.feira.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.utils.FilterProductDTO;
import com.aktie.feira.domain.dtos.utils.PageResultDTO;
import com.aktie.feira.domain.dtos.product.ProductDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.usecases.company.FindCompanyBy;
import com.aktie.feira.domain.usecases.product.CreateProduct;
import com.aktie.feira.domain.usecases.product.DisableProduct;
import com.aktie.feira.domain.usecases.product.FindAllProductBy;
import com.aktie.feira.domain.usecases.product.UpdateProduct;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;
import com.aktie.feira.presenters.dtos.response.ProductResDTO;
import com.aktie.feira.presenters.mappers.ProductResMapper;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class ProductService extends AbstractService {

    @Transactional
    public ProductDTO createProduct(String companyId, ProductDTO productDTO) {

        var company = findCompany(companyId);

        var createProduct = new CreateProduct(pgProductRepo, cloudinaryCdnRepo);

        return createProduct.execute(company, productDTO, defaultProductImageUrl);

    }

    public PageResultDTO<ProductResDTO> listAllProducts(FilterProductDTO filter) {

        var findAll = new FindAllProductBy(pgCompanyRepo, pgProductRepo);

        var pagebleResponse = findAll.execute(filter);

        if (ListUtil.isNotNullOrEmpty(pagebleResponse.getData())) {
            var response = pagebleResponse.getData().stream()
                    .map(ProductResMapper::toRestDTO)
                    .toList();

            return new PageResultDTO<ProductResDTO>(pagebleResponse, response);
        }

        return new PageResultDTO<ProductResDTO>(pagebleResponse, new ArrayList<>());
    }

    @Transactional
    public void disableProduct(String productId) {

        new DisableProduct(pgProductRepo).execute(productId);

    }

    @Transactional
    public ProductResDTO updateProduct(String companyId, String productId, ProductDTO productDTO) {

        var company = findCompany(companyId);

        var productUpdated = new UpdateProduct(pgProductRepo).execute(company, productId, productDTO);

        return ProductResMapper.toRestDTO(productUpdated);
    }

    private CompanyDTO findCompany(String companyId) {
        var query = List.of(new QueryFieldInfoVO("id", UUID.fromString(companyId)));

        var company = new FindCompanyBy(pgCompanyRepo).execute(query, true);

        if (company == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Empresa");
        }

        return company;
    }
}
