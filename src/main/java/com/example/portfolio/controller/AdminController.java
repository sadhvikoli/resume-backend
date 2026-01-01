package com.example.portfolio.controller;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;

import com.example.portfolio.api.ApiResponse;

@Path("/api/admin")
@Produces(MediaType.APPLICATION_JSON)
public class AdminController {

    @GET
    @Path("/me")
    public Response me(@Context SecurityContext securityContext) {

        String adminId = securityContext.getUserPrincipal().getName();

        return Response.ok(
            new ApiResponse<>(true, "Authenticated", adminId)
        ).build();
    }

    

}
