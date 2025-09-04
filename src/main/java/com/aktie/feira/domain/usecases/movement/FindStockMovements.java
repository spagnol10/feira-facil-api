package com.aktie.feira.domain.usecases.movement;

import java.util.List;
import java.util.stream.Collectors;

import com.aktie.feira.domain.repositories.IStockMovementRepository;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.database.postgres.mappers.PgStockMovementMapper;
import com.aktie.feira.infra.database.postgres.model.PgStockMovement;
import com.aktie.feira.infra.database.postgres.repositories.PgStockMovementRepository;

/**
 * @author WSpagnol
 */
public class FindStockMovements {

    private final IStockMovementRepository repository;

    public FindStockMovements(PgStockMovementRepository repository) {
        this.repository = repository;
    }

    public List<PgStockMovement> execute(String companyId, String productId, int page) {

//        var query = List.of(
//            new QueryFieldInfoVO("stock.company.id", Utils.getUUIDfromStr(companyId)),
//            new QueryFieldInfoVO("product.id", Utils.getUUIDfromStr(productId))
//        );
        var query = new QueryFieldInfoVO("stock.company.id", Utils.getUUIDfromStr(companyId));

        // TODO
        //VALIDAR PAGINAÇÃO COM QF
        var movements = repository.findAllBy(query);

        return movements.stream()
                .map(PgStockMovementMapper::toEntity)
                .collect(Collectors.toList());
    }
}
