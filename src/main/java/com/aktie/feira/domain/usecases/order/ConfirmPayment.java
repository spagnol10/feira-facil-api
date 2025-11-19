package com.aktie.feira.domain.usecases.order;

import java.math.BigDecimal;
import java.util.List;

import com.aktie.feira.domain.dtos.acquirer.CardTransactionDTO;
import com.aktie.feira.domain.dtos.order.SlitOrderRulesDTO;
import com.aktie.feira.domain.dtos.order.SplitOrderDTO;
import com.aktie.feira.domain.entities.OrderBO;
import com.aktie.feira.domain.mappers.CardTransactionMapper;
import com.aktie.feira.domain.repositories.IOrderRepository;
import com.aktie.feira.domain.repositories.IStockMovementRepository;
import com.aktie.feira.domain.repositories.external.IAcquirerTrxClient;

public class ConfirmPayment {

    private final IOrderRepository orderRepo;

    private final IStockMovementRepository stockMovementRepo;

    private final IAcquirerTrxClient acquirerTrxRepo;

    public ConfirmPayment(IOrderRepository orderRepo,
            IStockMovementRepository stockMovementRepo,
            IAcquirerTrxClient acquirerTrxRepo) {
        this.orderRepo = orderRepo;
        this.stockMovementRepo = stockMovementRepo;
        this.acquirerTrxRepo = acquirerTrxRepo;
    }

//    public void execute(String acquirerOrderId, CardTransactionDTO cardTransactionDTO) {
//
//        OrderBO bo = orderRepo.findAcquirerId(acquirerOrderId);
//
//        // captura a transação com as regras de split
//        // TODO REVISAR ESSE PONTO COM SPLIT CORRETO
//        var fixedSplit = new SplitOrderDTO();
//        var splitRules = new SlitOrderRulesDTO();
//        var splitRulesExternal = new SlitOrderRulesDTO();
//
//        splitRulesExternal.setAmount(BigDecimal.valueOf(50));
//        splitRulesExternal.setChageBackLiable(true);
//        splitRulesExternal.setProcessingFee(true);
//        splitRulesExternal.setRemainderFee(true);
//        splitRulesExternal.setAcquirerRecipientId(bo.getCompany().getAquirerConfig().getAcquirerId());
//
//        splitRules.setAmount(BigDecimal.valueOf(50));
//        splitRules.setChageBackLiable(false);
//        splitRules.setProcessingFee(false);
//        splitRules.setRemainderFee(false);
//
//        splitRules.setAcquirerRecipientId("re_cmcy5x3co39hr0l9t7t325kv6");
//
//        fixedSplit.setRules(List.of(splitRules, splitRulesExternal));
//
//        acquirerTrxRepo.capture(fixedSplit, cardTransactionDTO.getAcquirerChargeId());
//
//        // bo.getItems().forEach(item -> {
//            // var lastMoviment = stockMovementRepository.findLastMovement(bo.getCompany().getId().getValue().toString(),
//            //         item.getProduct().getId().getValue().toString());
//
//            // if (lastMoviment == null) {
//            //     throw new AktieException(EnumErrorCode.OBJETO_NAO_ENCONTRADO, "Movimento não encontrado.");
//            // }
//
//            // var newMovement = new StockMovementDTO();
//
//            // newMovement.setBalance(lastMoviment.getBalance().subtract(item.getQuantity()));
//            // newMovement.setType(EnumMovementType.DOWN);
//            // newMovement.setCategory(EnumMovementCategory.DAILY_SALE);
//
//            // newMovement.setProduct(ProductMapper.fromMovementToDTO(lastMoviment.getProduct()));
//            // newMovement.setStock(StockMapper.fromMovementToDTO(lastMoviment.getStock()));
//            // newMovement.setCompanyId(bo.getCompany().getId().getValue().toString());
//
//            // stockMovementRepository.create(StockMovementMapper.toBO(newMovement));
//        // });
//
//        bo.handlePay(CardTransactionMapper.toBO(cardTransactionDTO));
//
//        orderRepo.merge(bo);
//    }

    public OrderBO execute(String acquirerOrderId, CardTransactionDTO cardTransactionDTO) {
        OrderBO bo = orderRepo.findAcquirerId(acquirerOrderId);

        var fixedSplit = new SplitOrderDTO();
        var splitRules = new SlitOrderRulesDTO();
        var splitRulesExternal = new SlitOrderRulesDTO();

        splitRulesExternal.setAmount(BigDecimal.valueOf(50));
        splitRulesExternal.setChageBackLiable(true);
        splitRulesExternal.setProcessingFee(true);
        splitRulesExternal.setRemainderFee(true);
//        splitRulesExternal.setAcquirerRecipientId(bo.getCompany().getAquirerConfig().getAcquirerId());

        splitRules.setAmount(BigDecimal.valueOf(50));
        splitRules.setChageBackLiable(false);
        splitRules.setProcessingFee(false);
        splitRules.setRemainderFee(false);
        splitRules.setAcquirerRecipientId("re_cmcy5x3co39hr0l9t7t325kv6");

        fixedSplit.setRules(List.of(splitRules, splitRulesExternal));

        // QUando a Stone me responder eu consigo finalizar o processo
//        acquirerTrxRepo.capture(fixedSplit, cardTransactionDTO.getAcquirerChargeId());

        bo.handlePay(CardTransactionMapper.toBO(cardTransactionDTO));

        orderRepo.merge(bo);

        return bo;
    }


}
