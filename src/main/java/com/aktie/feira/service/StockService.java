package com.aktie.feira.service;

import com.aktie.feira.domain.dtos.utils.PageResultDTO;
import com.aktie.feira.domain.dtos.stock.StockDTO;
import com.aktie.feira.domain.dtos.stock.StockMovementDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.usecases.company.FindCompanyBy;
import com.aktie.feira.domain.usecases.movement.CreateStockMovement;
import com.aktie.feira.domain.usecases.movement.FindStockMovements;
import com.aktie.feira.domain.usecases.stock.CreateStock;
import com.aktie.feira.domain.usecases.stock.FindStockByCompanyId;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.model.PgStockMovement;
import com.aktie.feira.infra.utils.exception.AktieException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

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
    public void moveStock(StockMovementDTO movementDTO, String companyId, String productId) {
        movementDTO.setProductId(productId);
        movementDTO.setCompanyId(companyId);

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

    public PageResultDTO<PgStockMovement> listAllStockMovements(String companyId, String productId, Integer page) {

        if (companyId == null || companyId.isBlank()) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "ID da empresa");
        }

        if (Objects.isNull(page)) {
            page = 1;
        }

        if (page <= 0) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "page deve ser maior que 0");
        }

        var findStockBy = new FindStockByCompanyId(pgStockRepo);
        var stock = findStockBy.execute(companyId);

        if (stock == null) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Estoque");
        }

        var findMovements = new FindStockMovements(pgStockMovRepo);
        var movements = findMovements.execute(companyId, productId, page);

        // TODO refatorar para consulta paginada - PageResultDTO
        if (movements.isEmpty()) {
            return new PageResultDTO<>(List.of(), page, 0, 0);
        }

        var totalItems = movements.size();
        var totalPages = (int) Math.ceil((double) totalItems / 8);

        return new PageResultDTO<>(movements, page, totalItems, totalPages);
    }

}
