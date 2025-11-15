package com.aktie.feira.domain.usecases.movement;

import com.aktie.feira.domain.dtos.stock.StockMovementDTO;
import com.aktie.feira.domain.entities.StockBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumMovementType;
import com.aktie.feira.domain.mappers.ProductMapper;
import com.aktie.feira.domain.mappers.StockMapper;
import com.aktie.feira.domain.mappers.StockMovementMapper;
import com.aktie.feira.domain.repositories.IProductRepository;
import com.aktie.feira.domain.repositories.IStockMovementRepository;
import com.aktie.feira.domain.repositories.IStockRepository;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.utils.NumericUtil;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.infra.utils.exception.AktieException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Objects;

/**
 * @author WSpagnol
 */
public class CreateStockMovement {

    private IStockRepository stockRepo;

    private IStockMovementRepository stockMovRepo;

    private IProductRepository productRepo;

    public CreateStockMovement(IStockRepository stockRepo, IStockMovementRepository stockMovRepo,
            IProductRepository productRepo) {
        this.stockRepo = stockRepo;
        this.stockMovRepo = stockMovRepo;
        this.productRepo = productRepo;
    }

    public StockMovementDTO execute(StockMovementDTO movement) {

        validateFields(movement);

        var companyId = Utils.getUUIDfromStr(movement.getCompanyId());
        var productId = Utils.getUUIDfromStr(movement.getProductId());

        var queryCompany = List.of(new QueryFieldInfoVO("company.id", companyId));
        var query = List.of(new QueryFieldInfoVO("product.id", productId));

        var stock = stockRepo.findFirstBy(queryCompany);

        if (Objects.isNull(stock)) {
            throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO_FILTROS, "estoque", "id empresa");
        }

        //todo
        var lastMoviment = ListUtil.first(stockMovRepo.findLastMovBy(query));;

        if (EnumMovementType.SAIDA.equals(movement.getType())) {

            if (Objects.isNull(lastMoviment)) {
                throw new AktieException(EnumErrorCode.PRODUTO_SEM_MOVIMENTO);
            }

            var updatedBalance = lastMoviment.getBalance().subtract(movement.getQuantity());

            if (NumericUtil.isLess(updatedBalance, BigDecimal.ZERO)) {
                throw new AktieException(EnumErrorCode.ERRO_NEGOCIO,
                        "Movimento inválido. Saldo insuficiente para saída.");
            }

            validateCompany(lastMoviment.getStock(), movement.getCompanyId());

            movement.setBalance(updatedBalance);
            movement.setProduct(ProductMapper.fromMovementToDTO(lastMoviment));
            movement.setStock(StockMapper.toDTO(stock));
            movement.setCreatedAt(LocalDateTime.now(ZoneId.of("America/Sao_Paulo")));

            var createdBO = stockMovRepo.create(StockMovementMapper.toBO(movement));

            return StockMovementMapper.toDTO(createdBO);
        }

        var balance = movement.getQuantity();

        if (Objects.isNull(lastMoviment)) {
            var queryProduct = List.of(new QueryFieldInfoVO("id", productId));
            var productBO = productRepo.findFirstBy(queryProduct);

            if (Objects.isNull(productBO)) {
                throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Produto");
            }

            movement.setProduct(ProductMapper.toDTO(productBO));
        } else {
            validateCompany(lastMoviment.getStock(), movement.getCompanyId());

            movement.setProduct(ProductMapper.toDTO(lastMoviment.getProduct()));

            balance = balance.add(lastMoviment.getBalance());
        }

        movement.setBalance(balance);
        movement.setStock(StockMapper.toDTO(stock));
        movement.setCreatedAt(LocalDateTime.now(ZoneId.of("America/Sao_Paulo")));

        var createdBO = stockMovRepo.create(StockMovementMapper.toBO(movement));

        return StockMovementMapper.toDTO(createdBO);
    }

    private void validateCompany(StockBO stock, String companyId) {

        var stockCompanyId = stock.getCompany().getId().getValue().toString();

        if (!stockCompanyId.equals(companyId)) {
            throw new AktieException(EnumErrorCode.EMPRESA_INVALIDA_OPERACAO);
        }
        
    }
    
    private void validateFields(StockMovementDTO dto) {
        
//        if (Objects.isNull(dto.getType())) {
//            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "tipo");
//        }

        if (Objects.isNull(dto.getQuantity())) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "quantidade");
        }

        if (NumericUtil.isNullOrZero(dto.getQuantity())) {
            throw new AktieException(EnumErrorCode.VALOR_SUPERIOR_ZERO, "quantidade");
        }

//        if (StringUtil.isNullOrEmpty(dto.getProductId())) {
//            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "id produto");
//        }
//
//        if (StringUtil.isNullOrEmpty(dto.getCompanyId())) {
//            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "id empresa");
//        }

    }
}