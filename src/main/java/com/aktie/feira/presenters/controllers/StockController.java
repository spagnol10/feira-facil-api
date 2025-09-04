package com.aktie.feira.presenters.controllers;

import com.aktie.feira.domain.dtos.utils.FilterProductDTO;
import com.aktie.feira.domain.dtos.stock.StockMovementDTO;
import com.aktie.feira.service.StockService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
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
    public Response createMovement(@HeaderParam("companyId") String companyId,
                                   @HeaderParam("productId") String productId,
                                   StockMovementDTO movementDTO) {

        service.moveStock(movementDTO, companyId, productId);

        return Response.status(204).build();
    }

    @GET
    @Path("/movement/all")
    public Response listAllMovements(@HeaderParam("companyId") String companyId, @QueryParam("page") Integer page) {

        var filter = new FilterProductDTO();

        filter.setCategory(category);
        filter.setCompanyId(companyId);
        filter.setName(name);
        filter.setPage(page);
        filter.setInStock(inStock);

        var result = service.listAllStockMovements(companyId, page);

        return Response.ok(result).build();
    }

}
