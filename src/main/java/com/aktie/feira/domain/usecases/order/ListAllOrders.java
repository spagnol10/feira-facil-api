package com.aktie.feira.domain.usecases.order;

import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.dtos.order.OrderDTO;
import com.aktie.feira.domain.dtos.utils.PageResultDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.mappers.OrderMapper;
import com.aktie.feira.domain.repositories.IOrderRepository;
import com.aktie.feira.infra.utils.exception.AktieException;

/**
 * @author WSpagnol
 */
public class ListAllOrders {

    private IOrderRepository orderRepository;

    public ListAllOrders(IOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public PageResultDTO<OrderDTO> execute(String companyId,
                                           String status,
                                           String userDocument,
                                           String startDate,
                                           String endDate,
                                           int page) {
        validateInputs(companyId, page);

        UUID companyIdUUID = UUID.fromString(companyId);
        var orders = orderRepository.listAll(companyIdUUID, status, userDocument, startDate, endDate, page);

        List<OrderDTO> ordersDTO = orders.stream()
                .map(OrderMapper::toDTO)
                .toList();

        // TODO refatorar para consulta paginada - PageResultDTO
        var totalItems = ordersDTO.size();
        var totalPages = (int) Math.ceil((double) totalItems / 8);

        return new PageResultDTO<>(ordersDTO, page, totalItems, totalPages);
    }

    private void validateInputs(String companyId, int page) {
        if (companyId == null || companyId.isBlank()) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "Id da empresa é obrigatório");
        }
        if (page <= 0) {
            throw new AktieException(EnumErrorCode.CAMPO_OBRIGATORIO, "page deve ser maior que 0");
        }
    }
}
