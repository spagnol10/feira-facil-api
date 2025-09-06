package com.aktie.feira.infra.acquirer.pagarme.client;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeOrderDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeOrderResponseDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeOrderStatusDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeRecipientResponseDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeRegisterRecipientDTO;
import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeSplitDTO;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;

@RegisterRestClient(configKey = "pagarme-api")
public interface RestClientPagarme {

    @POST
    @Path("/core/v5/orders")
    @Consumes(MediaType.APPLICATION_JSON)
    PagarmeOrderResponseDTO createOrder(@HeaderParam("Authorization") String token,
            @HeaderParam("ServiceRefererName") String appName, PagarmeOrderDTO order);

    @PATCH
    @Path("/core/v5/orders/{orderId}/closed")
    @Consumes(MediaType.APPLICATION_JSON)
    void closeOrder(@HeaderParam("Authorization") String token, @HeaderParam("ServiceRefererName") String appName,
            @PathParam("orderId") String orderId, PagarmeOrderStatusDTO status);

    @DELETE
    @Path("/core/v5/charges/{chargeId}")
    @Consumes(MediaType.APPLICATION_JSON)
    void reverseCharge(@HeaderParam("Authorization") String token, @HeaderParam("ServiceRefererName") String appName,
            @PathParam("chargeId") String chargeId);

    @POST
    @Path("/core/v5/charges/{chargeId}/capture")
    @Consumes(MediaType.APPLICATION_JSON)
    void capture(@HeaderParam("Authorization") String token, @HeaderParam("ServiceRefererName") String appName,
            @PathParam("chargeId") String chargeId, PagarmeSplitDTO splitRules);

    @POST
    @Path("/core/v5/recipients")
    @Consumes(MediaType.APPLICATION_JSON)
    PagarmeRecipientResponseDTO createRecipient(@HeaderParam("Authorization") String token, 
        @HeaderParam("ServiceRefererName") String appName, PagarmeRegisterRecipientDTO recipientDTO);

}