package com.aktie.feira.presenters.controllers;

import com.aktie.feira.domain.dtos.sales.SalePeriodDTO;
import com.aktie.feira.service.SalePeriodService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;

/**
 * @author WSpagnol
 */
@Path("/api/v1/sale-period")
@RolesAllowed({"ADMIN", "SELLER"})
public class SalePeriodController {

    @Inject
    SalePeriodService salePeriodService;

    @POST
    @Path("/create")
    public Response createSalePeriod(SalePeriodDTO salePeriodDTO) {
        salePeriodService.createSalePeriod(salePeriodDTO);
        return Response.noContent().build();
    }

    @POST
    @Path("/finish")
    public Response finishSalePeriod(@QueryParam("companyId") String companyId) {
        return Response.ok(salePeriodService.finishSalePeriod(companyId)).build();
    }

    @GET
    @Path("/valid")
    public SalePeriodDTO getValidSalePeriod(@HeaderParam("companyId") String companyId) {
         return salePeriodService.getValidSalePeriod(companyId);
    }
}