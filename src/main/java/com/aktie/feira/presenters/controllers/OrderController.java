package com.aktie.feira.presenters.controllers;

import com.aktie.feira.domain.dtos.order.OrderDTO;
import com.aktie.feira.domain.dtos.utils.PageResultDTO;
import com.aktie.feira.presenters.dtos.response.OrderResDTO;
import com.aktie.feira.service.OrderService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

/**
 * @author WSpagnol
 */
@Path("api/v1/order")
@RolesAllowed({"ADMIN", "SELLER"})
public class OrderController {

    @Inject
    OrderService service;

    @POST
    public OrderResDTO create(OrderDTO dto) {
        return  service.create(dto);
    }

    @GET
    public OrderResDTO find(@HeaderParam("id") String id) {
        return service.findById(id);
    }

    @GET
    @Path("/all")
    public PageResultDTO<OrderDTO> listAll(
            @QueryParam("companyId") String companyId,
            @QueryParam("status") String status,
            @QueryParam("userDocument") String userDocument,
            @QueryParam("startDate") String startDate,
            @QueryParam("endDate") String endDate,
            @QueryParam("page") int page) {

        if (companyId == null || companyId.isEmpty()) {
            throw new WebApplicationException("Company ID é obrigatório", Response.Status.BAD_REQUEST);
        }

        return service.listAll(companyId, status, userDocument, startDate, endDate, page);
    }

    @PATCH
    @Path("/close")
    public OrderDTO close(@HeaderParam("id") String id) {
        return service.close(id);
    }

    @DELETE
    @Path("/reverse")
    public OrderDTO reverse(@HeaderParam("id") String id) {
        return service.reverse(id);
    }

}
    