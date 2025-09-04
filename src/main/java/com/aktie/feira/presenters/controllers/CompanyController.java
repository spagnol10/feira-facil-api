package com.aktie.feira.presenters.controllers;

import org.eclipse.microprofile.jwt.Claim;

import com.aktie.feira.domain.dtos.acquirer.AcquirerConfigDTO;
import com.aktie.feira.domain.dtos.utils.CnpjDTO;
import com.aktie.feira.domain.dtos.company.CompanyDTO;
import com.aktie.feira.domain.dtos.acquirer.PoiEventDTO;
import com.aktie.feira.service.CompanyService;

import jakarta.enterprise.context.RequestScoped;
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
@RequestScoped
@Path("api/v1/company")
public class CompanyController {

    @Inject
    CompanyService service;

    @Inject
    @Claim("uuid")
    String userId;

    @POST
    public Response create(CompanyDTO dto) {
        var company = service.create(dto, userId);

        return Response.ok(company).build();
    }

    @GET
    public CompanyDTO findById(@HeaderParam("id") String id) {
        return service.findById(id);
    }

    @PATCH
    public Response updateMainInfoFair(CompanyDTO dto) {
        service.updateMainInfoCompany(dto);

        return Response.status(200).build();
    }

    @DELETE
    public Response disable(@HeaderParam("id") String id) {
        service.disable(id);

        return Response.status(204).build();
    }

    @GET
    @Path("/acquirer-config")
    public AcquirerConfigDTO findAquirerConfig(@HeaderParam("companyId") String companyId) {
        return service.findByCompanyId(companyId);
    }

    @POST
    @Path("/acquirer-config")
    public AcquirerConfigDTO createAquirerConfig(@HeaderParam("companyId") String companyId, AcquirerConfigDTO dto) {
        return service.createConfig(companyId, dto);
    }

    @PATCH
    @Path("/acquirer-config")
    public AcquirerConfigDTO updateAquirerConfig(@HeaderParam("id") Integer id, AcquirerConfigDTO dto) {
        return service.updateConfig(id, dto);
    }

    @POST
    @Path("/acquirer-config/poi/event")
    public PoiEventDTO createPoiEvent(PoiEventDTO dto) {
        return service.createPoiEvent(dto);
    }

    // @POST
    // @Path("acquirer-config/poi")
    // @RolesAllowed("ADMIN")
    // public Response associatePoiWithEvent(@HeaderParam("eventId") String eventId,
    // String serial) {
    // service.associatePoiWithEvent(eventId, serial);
    // return Response.status(201).build();
    // }

    // @POST
    // @Path("acquirer-config/poi/active")
    // public Response activatePoi(String serialNumber, String description) {
    // service.activatePoi(serialNumber, description);
    // return Response.status(200).build();
    // }

    @GET
    @Path("/cnpj")
    public Response findCnpjData(@HeaderParam("cnpj") String cnpj) {
        CnpjDTO result = service.findCnpjData(cnpj);

        return Response.ok(result).build();
    }

}