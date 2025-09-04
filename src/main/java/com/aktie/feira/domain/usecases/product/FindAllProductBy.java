package com.aktie.feira.domain.usecases.product;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

import com.aktie.feira.domain.dtos.utils.FilterProductDTO;
import com.aktie.feira.domain.dtos.utils.PageResultDTO;
import com.aktie.feira.domain.dtos.product.ProductDTO;
import com.aktie.feira.domain.entities.CompanyBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumProductCategory;
import com.aktie.feira.domain.mappers.ProductMapper;
import com.aktie.feira.domain.repositories.ICompanyRepository;
import com.aktie.feira.domain.repositories.IProductRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.NumericUtil;
import com.aktie.feira.domain.utils.StringUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class FindAllProductBy {

    private final ICompanyRepository companyRepo;

    private final IProductRepository productRepo;

    private static final int DEFAULT_PAGE_SIZE = 8;

    public FindAllProductBy(ICompanyRepository companyRepo, IProductRepository productRepo) {
        this.companyRepo = companyRepo;
        this.productRepo = productRepo;
    }

    public PageResultDTO<ProductDTO> execute(FilterProductDTO filter) {

        if (NumericUtil.isNullOrZero(filter.getPage())) {
            filter.setPage(1);
        }

        validateInputs(filter.getCompanyId(), filter.getPage());

        var companyUUID = Utils.getUUIDfromStr(filter.getCompanyId());
        var company = findCompany(companyUUID);

        if (company == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Empresa");
        }

        var query = getQueryFieldInfoVOs(filter, companyUUID, true);

        var allProducts = productRepo.findAllPaged(query);

        var productsDTO = ListUtil.stream(allProducts.getData())
                .map(ProductMapper::toDTO)
                .collect(Collectors.toList());

        return new PageResultDTO<ProductDTO>(allProducts, productsDTO);
    }

    private void validateInputs(String companyId, int page) {

        if (companyId == null || companyId.isBlank()) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Id da empresa");
        }

        if (page <= 0) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "page deve ser maior que 0");
        }

    }

    private CompanyBO findCompany(UUID companyId) {
        var query = List.of(new QueryFieldInfoVO("id", companyId));

        return companyRepo.findFirstBy(query);
    }

    public List<QueryFieldInfoVO> getQueryFieldInfoVOs(FilterProductDTO filter, UUID companyUUID, boolean isStock) {

        var queryList = Utils.toQueryField(
                "company.id", companyUUID,
                "inStock", filter.isInStock(),
                "page", filter.getPage(),
                "pageSize", Objects.isNull(filter.getPageSize()) ? DEFAULT_PAGE_SIZE : filter.getPageSize());

        if (StringUtil.isNotNullOrEmpty(filter.getCategory())) {
            var category = EnumProductCategory.parseByKey(filter.getCategory());

            queryList.add(new QueryFieldInfoVO(isStock ? "product.category" : "category", category));
        }

        if (StringUtil.isNotNullOrEmpty(filter.getName())) {
            queryList.add(new QueryFieldInfoVO(isStock ? "product.name" : "name", filter.getName()));
        }

        return queryList;
    }

}
