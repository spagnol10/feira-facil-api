package com.aktie.feira.domain.repositories.external;

import com.aktie.feira.domain.dtos.order.OrderDTO;
import com.aktie.feira.domain.dtos.order.SplitOrderDTO;

public interface IAcquirerTrxClient {

    OrderDTO create(OrderDTO dto);

    void close(String acquirerOrderId, String status);

    void capture(SplitOrderDTO dto, String acquirerChargeId);
    
    void reverse(String acquirerChargeId);

}
