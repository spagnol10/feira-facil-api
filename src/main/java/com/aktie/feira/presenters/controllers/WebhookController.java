package com.aktie.feira.presenters.controllers;

import org.jboss.logging.Logger;

import com.aktie.feira.infra.acquirer.pagarme.dto.PagarmeNotificationDTO;
import com.aktie.feira.service.WebhookService;

import io.vertx.core.json.Json;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

/**
 * @author WSpagnol
 */
@Path("/api/v1/webhook/pagarme")
public class WebhookController {
    
    @Inject
    private Logger logger;

    @Inject
    WebhookService service;
    
    @POST
    @Path("/order")
    public Response processOrderNotification(PagarmeNotificationDTO dto) {
        logger.info("Received order notification: " + Json.encodePrettily(dto));
        
        return service.processOrderNotification(dto);
    }
    
    @POST
    @Path("/recipient")
    public Response processRecipientNotification(PagarmeNotificationDTO dto) {
        logger.info("Received recipient notification: " + Json.encodePrettily(dto));

        return service.processRecipientNotification(dto);
    }

}
