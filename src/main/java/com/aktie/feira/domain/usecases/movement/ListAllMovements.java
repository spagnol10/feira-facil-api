package com.aktie.feira.domain.usecases.movement;

import com.aktie.feira.domain.dtos.StockMovementViewDTO;
import com.aktie.feira.domain.dtos.stock.StockMovementDTO;
import com.aktie.feira.domain.dtos.utils.GenericFilterDTO;
import com.aktie.feira.domain.dtos.utils.PageResultDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.StockMovementMapper;
import com.aktie.feira.domain.repositories.IStockMovementRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.NumericUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.repositories.PgStockMovementRepository;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


public class ListAllMovements {

    private final IStockMovementRepository repository;

    private static final int DEFAULT_PAGE_SIZE = 8;

    public ListAllMovements(PgStockMovementRepository repository) {
        this.repository = repository;
    }

    public PageResultDTO<StockMovementDTO> execute(GenericFilterDTO filter) {

        if (NumericUtil.isNullOrZero(filter.getPage())) {
            filter.setPage(1);
        }

        validateInputs(filter.getCompanyId(), filter.getPage());

        var query = List.of(new QueryFieldInfoVO("company.id", Utils.getUUIDfromStr(filter.getCompanyId())));

        var queryList = Utils.toQueryField(
                "company.id", Utils.getUUIDfromStr(filter.getCompanyId()),
                "page", filter.getPage(),
                "pageSize", Objects.isNull(filter.getPageSize()) ? DEFAULT_PAGE_SIZE : filter.getPageSize());

        var movements = repository.findAllMovementsPaged(queryList);

        List<StockMovementViewDTO> movementList = repository.findAllWithDetails("PAID");

        var stockMovements = ListUtil.stream(movements.getData())
                .map(StockMovementMapper::toDTO)
                .collect(Collectors.toList());

        return new PageResultDTO<StockMovementDTO>(movements, stockMovements);
    }

    private void validateInputs(String companyId, int page) {

        if (companyId == null || companyId.isBlank()) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Id da empresa");
        }

        if (page <= 0) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "page deve ser maior que 0");
        }

    }

}
