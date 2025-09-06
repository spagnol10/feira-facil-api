package com.aktie.feira.presenters.controllers;

import com.aktie.feira.domain.dtos.utils.FilterProductDTO;
import com.aktie.feira.domain.dtos.stock.StockMovementDTO;
import com.aktie.feira.domain.dtos.utils.GenericFilterDTO;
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
public class MovementStockController {

    @Inject
    StockService service;

    @POST
    @Path("/movement")
    public Response createMovement(@HeaderParam("companyId") String companyId,
                                   @HeaderParam("productId") String productId,
                                   StockMovementDTO movementDTO) {

        movementDTO.setCompanyId(companyId);
        movementDTO.setProductId(productId);

        service.moveStock(movementDTO);

        return Response.status(204).build();
    }

//    @GET
//    @Path("/movement/all")
//    public Response listAllMovements(@HeaderParam("companyId") String companyId,
//                                     @HeaderParam("companyId")String productId,
//                                     @QueryParam("page") Integer page) {
//
//        var result = service.listAllStockMovements(companyId, productId, page);
//
//        return Response.ok(result).build();
//    }

    @GET
    @Path("/movement/all")
    public Response listAllMovements(@HeaderParam("companyId") String companyId, @QueryParam("page") Integer page) {

        var filter = new GenericFilterDTO();

        filter.setCompanyId(companyId);
        filter.setPage(page);

        var result = service.listAllStockMovements(filter);

        return Response.ok(result).build();
    }

}
