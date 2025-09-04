package com.aktie.feira.infra.cnpj.client;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import com.aktie.feira.infra.cnpj.dto.ExternalCnpjDataDTO;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/**
 * 
 * @author Wellynton Spagnol
 */
@RegisterRestClient(configKey = "cnpj-api")
public interface RestClientCnpj {

    @GET
    @Path("/{cnpj}")
    @Produces(MediaType.APPLICATION_JSON)
    ExternalCnpjDataDTO getCnpjData(@PathParam("cnpj") String cnpj);

}
