package com.aktie.feira.infra.acquirer.pagarme.repositories;

import com.aktie.feira.infra.acquirer.pagarme.dto.*;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import com.aktie.feira.domain.dtos.order.OrderDTO;
import com.aktie.feira.domain.dtos.order.SplitOrderDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.repositories.external.IAcquirerTrxClient;
import com.aktie.feira.infra.acquirer.pagarme.client.RestClientPagarme;
import com.aktie.feira.infra.acquirer.pagarme.mapper.PagarmeOrderMapper;
import com.aktie.feira.infra.acquirer.pagarme.mapper.PagarmeSplitMapper;
import com.aktie.feira.infra.utils.exception.AktieException;
import com.aktie.feira.infra.utils.exception.WebApplicationExceptionConverter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;

import java.util.List;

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
//            var mockResponse = mockResponse();
//
//            dto.setAcquirerTrxId(mockResponse.getId());
//
//            return dto;

            var response = restClient.createOrder(token, serviceName, pgmeDTO);

            dto.setAcquirerTrxId(response.getId());

            return dto;
        } catch (Exception ex) {
            throw handleException(ex);
        }
    }

//    public PagarmeOrderResponseDTO mockResponse(){
//        var item1 = new PagarmeOrderItemDTO();
//        item1.setAmount(15900);
//        item1.setDescription("Camiseta Preta Gola Redonda");
//        item1.setQuantity(1);
//        item1.setCode("ITEM-001");
//
//        var item2 = new PagarmeOrderItemDTO();
//        item2.setAmount(10000);
//        item2.setDescription("Tênis Esportivo Masculino");
//        item2.setQuantity(1);
//        item2.setCode("ITEM-002");
//
//        var customer = new PagarmeCustomerDTO();
//        customer.setName("Wellynton Spagnol");
//        customer.setType("individual");
//        customer.setEmail("wellynton.spagnol@example.com");
//        customer.setDocument("12345678909");
//        customer.setDocumentType("CPF");
//
//        var paymentSetup = new PagarmePaymentSetupDTO();
//        paymentSetup.setType("credit_card");
//        paymentSetup.setInstallmentType("merchant");
//        paymentSetup.setInstallments(3);
//
//        var poiPayment = new PagarmePoiPaymentDTO();
//        poiPayment.setVisible(true);
//        poiPayment.setDisplayName("Caixa 01 - FeiraFácil");
//        poiPayment.setDevicesSerial(List.of("SN1234567890", "SN9876543210"));
//        poiPayment.setPaymentSetup(paymentSetup);
//
//        var order = new PagarmeOrderDTO();
//        order.setItems(List.of(item1, item2));
//        order.setCustomer(customer);
//        order.setPoiPayment(poiPayment);
//        order.setClosed(false);
//
//        var response = new PagarmeOrderResponseDTO();
//        response.setId("ord_9a1b2c3d4e5f6g7h8i9j");
//        response.setCode("ORDER-12345");
//        response.setAmount(25900);
//        response.setCurrency("BRL");
//        response.setClosed(false);
//        response.setOrder(order);
//
//        return response;
//    }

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
