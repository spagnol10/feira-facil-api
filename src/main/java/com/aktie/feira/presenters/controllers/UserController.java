package com.aktie.feira.presenters.controllers;

import java.util.List;

import org.eclipse.microprofile.jwt.Claim;

import com.aktie.feira.domain.dtos.user.CompleteRegisterUserDTO;
import com.aktie.feira.domain.dtos.user.PreRegisterUserDTO;
import com.aktie.feira.domain.dtos.user.SimplifiedUserDTO;
import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.infra.utils.exception.AktieException;
import com.aktie.feira.service.UserService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;

/**
 * @author WSpagnol
 */
@RequestScoped
@Path("api/v1/user")
public class UserController {

    @Inject
    UserService service;

    @Inject
    @Claim("uuid")
    String userId;

    @POST
    @Path("/pre")
    public Response preRegister(@HeaderParam("Origin") String origin, @HeaderParam("Authorization") String auth,
            @HeaderParam("localKey") String localKey, PreRegisterUserDTO dto) {

        if (service.isExpectedLocalKey(localKey) ||
                (service.isSiteFeiraFacil(origin) && service.isExpectedFrontKey(auth))) {

            service.preRegister(dto);

            return Response.status(Response.Status.CREATED).build();
        }

        throw new AktieException(EnumErrorCode.CREDENCIAIS_INVALIDAS);
    }

    @POST
    @RolesAllowed({ "ADMIN", "SELLER", "CUSTOMER" })
    public Response completeRegister(CompleteRegisterUserDTO dto) {
        service.completeRegister(dto, userId);

        return Response.status(Response.Status.NO_CONTENT).build();
    }

    @POST
    @Path("/simplified")
    @RolesAllowed({ "ADMIN", "SELLER" })
    public Response simplifiedRegister(SimplifiedUserDTO dto) {
        service.simplifiedRegister(dto);

        return Response.status(Response.Status.CREATED).build();
    }

    @PATCH
    @RolesAllowed({ "ADMIN", "SELLER", "CUSTOMER" })
    public Response update(UserDTO dto) {
        service.update(dto, userId);

        return Response.noContent().build();
    }

    @DELETE
    @RolesAllowed({ "ADMIN" })
    public Response disable() {
        service.disable(userId);

        return Response.noContent().build();
    }

    @GET
    @RolesAllowed({ "ADMIN", "SELLER", "CUSTOMER" })
    public UserDTO findById() {
        return service.findById(userId);
    }

    @GET
    @Path("/all")
    @RolesAllowed({ "ADMIN", "SELLER" })
    public Response findAllCustomers(@QueryParam("name") String name, @QueryParam("document") String document) {
        List<UserDTO> customers = service.findCustomersByFilters(name, document);

        return Response.ok(customers).build();
    }

    @POST
    @Path("/send-token")
    public Response sendToken(@HeaderParam("Origin") String origin, @HeaderParam("Authorization") String auth,
            @HeaderParam("localKey") String localKey, @HeaderParam("phone") String phone) {

        if (service.isExpectedLocalKey(localKey) ||
                (service.isSiteFeiraFacil(origin) && service.isExpectedFrontKey(auth))) {
            service.sendConfirmationToken(phone);

            return Response.noContent().build();
        }

        throw new AktieException(EnumErrorCode.CREDENCIAIS_INVALIDAS);
    }

    @POST
    @Path("/send-reset-token")
    public Response sendResetToken(@HeaderParam("Origin") String origin, @HeaderParam("Authorization") String auth,
            @HeaderParam("localKey") String localKey, @HeaderParam("phone") String phone) {

        if (service.isExpectedLocalKey(localKey) ||
                (service.isSiteFeiraFacil(origin) && service.isExpectedFrontKey(auth))) {
            service.sendResetToken(phone);

            return Response.noContent().build();
        }

        throw new AktieException(EnumErrorCode.CREDENCIAIS_INVALIDAS);
    }

    @GET
    @Path("/validate-token")
    public Response validateToken(@HeaderParam("Origin") String origin, @HeaderParam("Authorization") String auth,
            @HeaderParam("localKey") String localKey, @HeaderParam("token") String token) {

        if (service.isExpectedLocalKey(localKey) ||
                (service.isSiteFeiraFacil(origin) && service.isExpectedFrontKey(auth))) {
            service.validateToken(token);

            return Response.noContent().build();
        }

        throw new AktieException(EnumErrorCode.CREDENCIAIS_INVALIDAS);
    }

    @POST
    @Path("/reset-password")
    public Response resetPassword(@HeaderParam("Origin") String origin, @HeaderParam("Authorization") String auth,
            @HeaderParam("localKey") String localKey, @HeaderParam("phone") String phone,
            @HeaderParam("password") String password, @HeaderParam("token") String token) {

        service.resetPassword(phone, password, token);

        return Response.noContent().build();
    }
}