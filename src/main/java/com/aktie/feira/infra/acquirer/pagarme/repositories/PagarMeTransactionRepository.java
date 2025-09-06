package com.aktie.feira.infra.acquirer.pagarme.repositories;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import com.aktie.feira.domain.dtos.order.OrderDTO;
import com.aktie.feira.domain.dtos.order.SplitOrderDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.external.IAcquirerTrxClient;
import com.aktie.feira.infra.acquirer.pagarme.client.RestClientPagarme;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeOrderStatusDTO;
import com.aktie.feira.infra.acquirer.pagarme.mapper.PagarmeOrderMapper;
import com.aktie.feira.infra.acquirer.pagarme.mapper.PagarmeSplitMapper;
import com.aktie.feira.infra.utils.exception.AktieException;
import com.aktie.feira.infra.utils.exception.WebApplicationExceptionConverter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;

@ApplicationScoped
public class PagarMeTransactionRepository implements IAcquirerTrxClient {

    @Inject
    @RestClient
    RestClientPagarme restClient;

    @ConfigProperty(name = "pagarme.token")
    private String token;

    @ConfigProperty(name = "pagarme.service.name")
    private String serviceName;

    @Override
    public OrderDTO create(OrderDTO dto) {

        var pgmeDTO = PagarmeOrderMapper.toPagarme(dto);

        try {
            var response = restClient.createOrder(token, serviceName, pgmeDTO);

            dto.setAcquirerTrxId(response.getId());

            return dto;
        } catch (Exception ex) {
            throw handleException(ex);
        }
    }

    @Override
    public void close(String acquirerOrderId, String status) {
        try {
            var orderStatus = new PagarmeOrderStatusDTO(status);

            restClient.closeOrder(token, serviceName, acquirerOrderId, orderStatus);
        } catch (Exception ex) {
            throw handleException(ex);
        }
    }

    @Override
    public void capture(SplitOrderDTO dto, String acquirerChargeId) {
        try {
            var pgmeDTO = PagarmeSplitMapper.toPagarme(dto);

            restClient.capture(token, serviceName, acquirerChargeId, pgmeDTO);
        } catch (Exception ex) {
            throw handleException(ex);
        }
    }

    @Override
    public void reverse(String acquirerChargeId) {
        try {
            restClient.reverseCharge(token, serviceName, acquirerChargeId);
        } catch (Exception ex) {
            throw handleException(ex);
        }
    }

    public AktieException handleException(Exception ex) {
        if (ex instanceof WebApplicationException) {
            var response = WebApplicationExceptionConverter.convertExceptionToObject((WebApplicationException) ex,
                    String.class);

            System.out.println(response);
        }

        return new AktieException(EnumErrorCode.ERRO_COMUNICACAO, "Stone");
    }
}
