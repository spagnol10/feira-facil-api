package com.aktie.feira.service;

import java.time.LocalDateTime;

import com.aktie.feira.domain.dtos.stock.StockMovementDTO;
import com.aktie.feira.domain.enums.EnumMovementType;
import com.aktie.feira.domain.usecases.movement.CreateStockMovement;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeNotificationDataDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeNotificationDataOrderDTO;
import org.jboss.logging.Logger;

import com.aktie.feira.domain.dtos.acquirer.CardTransactionDTO;
import com.aktie.feira.domain.enums.EnumCardTransactionStatus;
import com.aktie.feira.domain.usecases.company.ConfirmRecipientRegister;
import com.aktie.feira.domain.usecases.order.ConfirmPayment;
import com.aktie.feira.domain.utils.NumericUtil;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeNotificationDTO;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class WebhookService extends AbstractService {

    @Inject
    private Logger logger;

    @Transactional
    public Response processOrderNotification(PagarmeNotificationDTO dto) {
        try {
            var confirmPayment = new ConfirmPayment(pgOrderRepo, pgStockMovRepo, pagarMeTrxRepo);

            CardTransactionDTO cardTransactionDTO = new CardTransactionDTO();
            cardTransactionDTO.setAcquirerChargeId(dto.getData().getId());
            cardTransactionDTO.setAmount(NumericUtil.intToBigDecimal(dto.getData().getAmount()));
            cardTransactionDTO.setStatus(EnumCardTransactionStatus.PAID);
            cardTransactionDTO.setTransactionDate(LocalDateTime.now());

            var order = confirmPayment.execute(dto.getData().getOrder().getId(), cardTransactionDTO);

            //Gera movimento de SAÍDA de estoque
            var createStockMovement = new CreateStockMovement(pgStockRepo, pgStockMovRepo, pgProductRepo);

            order.getItems().forEach(item -> {
                var movement = new StockMovementDTO();
                movement.setCompanyId(order.getCompany().getId().getValue().toString());
                movement.setProductId(item.getProduct().getId().getValue().toString());
                movement.setQuantity(item.getQuantity());
                movement.setType(EnumMovementType.SAIDA);
                createStockMovement.execute(movement);
            });

            return Response.noContent().build();

        } catch (Exception ex) {
            logger.error("Erro ao processar notificação de pedido", ex);
            return Response.noContent().build();
        }
    }

    @Transactional
    public Response processRecipientNotification(PagarmeNotificationDTO dto) {
        try {
            var createdRecipient = new ConfirmRecipientRegister(pgAcquirerConfRepo);

            createdRecipient.execute(dto.getData().getId(), dto.getData().getStatus());

            return Response.noContent().build();
        } catch (Exception ex) {
            logger.error("Erro ao processar notificação de pedido", ex);
            return Response.noContent().build();
        }
    }

}
