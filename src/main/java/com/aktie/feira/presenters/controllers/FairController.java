package com.aktie.feira.presenters.controllers;

import java.util.List;

import com.aktie.feira.domain.dtos.fair.FairDTO;
import com.aktie.feira.service.FairService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

/**
 * @author WSpagnol
 */
@Path("api/v1/fair")
@RolesAllowed({ "ADMIN", "SELLER" })
public class FairController {
    
    @Inject
    FairService service;
    
    @POST
    public Response create(FairDTO dto) {
        service.create(dto);

        return Response.status(201).build();
    }

    @PATCH
    public Response updateMainInfoFair(FairDTO dto) {
        service.updateMainInfoFair(dto);

        return Response.status(200).build();
    }

    @DELETE
    public Response disable(@HeaderParam("id") String id) {
        service.disable(id);

        return Response.status(204).build();
    }

    @GET
    public FairDTO findById(@HeaderParam("id") String id) {
        return service.findById(id);
    }

    @GET
    @Path("/location")
    public List<FairDTO> findByCityState(@HeaderParam("city") String city, @HeaderParam("state") String state) {
        return service.findByCityState(city, state);
    }

    @PATCH
    @RolesAllowed({ "ADMIN" })
    @Path("/perform-validation")
    public Response performValidation(@HeaderParam("id") String id) {
        service.performValidate(id);

        return Response.status(204).build();
    }

}

