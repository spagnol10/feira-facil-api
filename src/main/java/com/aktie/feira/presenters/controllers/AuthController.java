package com.aktie.feira.presenters.controllers;

import com.aktie.feira.presenters.dtos.request.LoginDTO;
import com.aktie.feira.presenters.dtos.generic.TokenDTO;
import com.aktie.feira.service.AuthService;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

/**
 * @author WSpagnol
 */
@Path("api/v1/auth")
public class AuthController {

    @Inject
    AuthService service;
    
    @POST
    public TokenDTO login(LoginDTO dto) {
        return service.genToken(dto);
    }

}
