package com.aktie.feira.presenters.controllers;

import com.aktie.feira.domain.dtos.StockMovementDTO;
import com.aktie.feira.service.StockService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;

/**
 * @author WSpagnol
 */
@Path("api/v1/stock")
@RolesAllowed({ "ADMIN", "SELLER" })
public class StockController {

    @Inject
    StockService service;

    @POST
    @Path("/movement")
    public Response createMovement(StockMovementDTO movementDTO) {
        service.moveStock(movementDTO);

        return Response.status(204).build();
    }

    @GET
    @Path("/movement/all")
    public Response listAllMovements(@QueryParam("companyId") String companyId,
            @QueryParam("productId") String productId, @QueryParam("page") Integer page) {

        var result = service.listAllStockMovements(companyId, productId, page);

        return Response.ok(result).build();
    }

}
