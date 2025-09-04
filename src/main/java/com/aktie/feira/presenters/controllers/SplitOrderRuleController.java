package com.aktie.feira.presenters.controllers;

import com.aktie.feira.domain.dtos.order.SplitOrderDTO;
import com.aktie.feira.service.SplitOrderRuleService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;

@RequestScoped
@Path("/split-order-rule")
@RolesAllowed({"ADMIN"})
public class SplitOrderRuleController {

    @Inject
    SplitOrderRuleService splitService;

    @POST
    public Response createSplitOrderRule(SplitOrderDTO splitOrderDTO) {
        splitService.createSplitOrderRule(splitOrderDTO);

        return Response.status(Response.Status.CREATED).build();
    }

    @GET
    public SplitOrderDTO getSplitOrderRules(@QueryParam("companyId") String companyId) {
       return splitService.findSplitOrderByComapnyId(companyId);

    }
}
