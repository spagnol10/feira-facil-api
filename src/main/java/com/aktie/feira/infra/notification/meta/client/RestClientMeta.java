package com.aktie.feira.infra.notification.meta.client;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import com.aktie.feira.infra.notification.meta.dto.WhatsAppMessageDTO;
import com.aktie.feira.infra.notification.meta.dto.WhatsAppResponseDTO;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;

@RegisterRestClient(configKey = "whatsapp-api")
public interface RestClientMeta {

    @POST
    @Path("/{metaCode}/messages")
    @Consumes(MediaType.APPLICATION_JSON)
    WhatsAppResponseDTO send(@HeaderParam("Authorization") String metaToken,
            @PathParam("metaCode") String metaCode, WhatsAppMessageDTO message);

}