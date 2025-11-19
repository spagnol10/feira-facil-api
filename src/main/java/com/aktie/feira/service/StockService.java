package com.aktie.feira.service;

import com.aktie.feira.domain.dtos.StockMovementViewDTO;
import com.aktie.feira.domain.dtos.utils.FilterProductDTO;
import com.aktie.feira.domain.dtos.utils.GenericFilterDTO;
import com.aktie.feira.domain.dtos.utils.PageResultDTO;
import com.aktie.feira.domain.dtos.stock.StockDTO;
import com.aktie.feira.domain.dtos.stock.StockMovementDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.StockMovementMapper;
import com.aktie.feira.domain.usecases.company.FindCompanyBy;
import com.aktie.feira.domain.usecases.movement.CreateStockMovement;
import com.aktie.feira.domain.usecases.movement.FindStockMovements;
import com.aktie.feira.domain.usecases.movement.ListAllMovements;
import com.aktie.feira.domain.usecases.stock.CreateStock;
import com.aktie.feira.domain.usecases.stock.FindStockByCompanyId;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.model.PgStockMovement;
import com.aktie.feira.infra.utils.exception.AktieException;
import com.aktie.feira.presenters.dtos.response.ProductResDTO;
import com.aktie.feira.presenters.dtos.response.StockMovementResponseDTO;
import com.aktie.feira.presenters.mappers.ProductResMapper;
import com.aktie.feira.presenters.mappers.StockMovementResMapper;
import com.cloudinary.utils.StringUtils;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class StockService extends AbstractService {

    @Transactional
    public StockDTO createStock(String companyId) {
        UUID companyUUID = Utils.getUUIDfromStr(companyId);

        var findCompanyBy = new FindCompanyBy(pgCompanyRepo);
        var queryCompany = List.of(new QueryFieldInfoVO("id", companyUUID));
        var company = findCompanyBy.execute(queryCompany, true);

        if (company == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Empresa");
        }

        var createStock = new CreateStock(pgStockRepo);

        return createStock.execute(company);
    }

    @Transactional
    public void moveStock(StockMovementDTO movementDTO) {
        var findStockBy = new FindStockByCompanyId(pgStockRepo);

        var stock = findStockBy.execute(movementDTO.getCompanyId());

        if (stock.getId() == null) {
            stock = createStock(movementDTO.getCompanyId());
        }

        movementDTO.setStock(stock);

        handleMovement(movementDTO);
    }

    @Transactional
    public StockMovementDTO handleMovement(StockMovementDTO movementDTO) {
        var createStockMovement = new CreateStockMovement(
                pgStockRepo, pgStockMovRepo, pgProductRepo);

        return createStockMovement.execute(movementDTO);
    }

    @Transactional
    public PageResultDTO<StockMovementResponseDTO> listAllStockMovements(GenericFilterDTO filter) {

        if (StringUtils.isEmpty(filter.getCompanyId())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "ID da empresa");
        }

        if (Objects.isNull(filter.getPage())) {
            filter.setPage(1);
        }

        if (filter.getPage() <= 0) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "page deve ser maior que 0");
        }

        var findStockBy = new FindStockByCompanyId(pgStockRepo);
        var stock = findStockBy.execute(filter.getCompanyId());

        if (stock == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Estoque");
        }

        var listAllMovements = new ListAllMovements(pgStockMovRepo);
        var pagebleResponse = listAllMovements.execute(filter);

        // TODO refatorar para consulta paginada - PageResultDTO

        if (ListUtil.isNotNullOrEmpty(pagebleResponse.getData())) {
            var response = pagebleResponse.getData().stream()
                    .map(StockMovementResMapper::toRestDTO)
                    .toList();

            return new PageResultDTO<StockMovementResponseDTO>(pagebleResponse, response);
        }

        return new PageResultDTO<StockMovementResponseDTO>(pagebleResponse, new ArrayList<>());
    }

}
