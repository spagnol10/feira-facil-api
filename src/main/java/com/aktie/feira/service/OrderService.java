package com.aktie.feira.service;

import com.aktie.feira.domain.dtos.order.OrderDTO;
import com.aktie.feira.domain.dtos.utils.PageResultDTO;
import com.aktie.feira.domain.enums.EnumOrderStatus;
import com.aktie.feira.domain.usecases.order.CloseOrder;
import com.aktie.feira.domain.usecases.order.CreateOrder;
import com.aktie.feira.domain.usecases.order.FindOrderBy;
import com.aktie.feira.domain.usecases.order.ListAllOrders;
import com.aktie.feira.domain.usecases.order.ReverseOrder;
import com.aktie.feira.presenters.dtos.response.OrderResDTO;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class OrderService extends AbstractService {

    @Transactional
    public OrderResDTO create(OrderDTO dto) {
        var orderDTO = new CreateOrder(
                pgOrderRepo,
                pgSalePeriodRepo,
                pgStockMovRepo,
                pgUserRepo,
                pagarMeTrxRepo).execute(dto);

        return new OrderResDTO(orderDTO.getId(), orderDTO.getStatus());
    }

    public PageResultDTO<OrderDTO> listAll(String companyId, String status, String userDocument,
                                           String startDate, String endDate, int page) {
        return new ListAllOrders(pgOrderRepo).execute(companyId, status, userDocument, startDate, endDate, page);
    }

    public OrderResDTO findById(String orderId) {
        var orderDTO = new FindOrderBy(pgOrderRepo).execute(orderId);

        //Foi feito dessa maneira para simular localmente a notificaçao da PagaMe
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        orderDTO.setStatus(EnumOrderStatus.PAID);

        return new OrderResDTO(orderDTO.getId(), orderDTO.getStatus());
    }

    @Transactional
    public OrderDTO close(String orderId) {
        var closeOrder = new CloseOrder(pgOrderRepo, pagarMeTrxRepo);

        return closeOrder.execute(orderId);
    }

    @Transactional
    public OrderDTO reverse(String orderId) {
        var reverseOrder = new ReverseOrder(pgOrderRepo, pagarMeTrxRepo);

        return reverseOrder.execute(orderId);
    }

}
