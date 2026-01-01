package com.example.portfolio.controller;

import jakarta.validation.Validator;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.PortfolioConfiguration;
import com.example.portfolio.api.ApiResponse;
import com.example.portfolio.api.profile.ProfileRequest;
import com.example.portfolio.service.ProfileService;

@Path("/api/admin/profile")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ProfileAdminController extends BaseController {

    private final ProfileService service;

    public ProfileAdminController(
        PortfolioConfiguration config,
        Validator validator,
        Jdbi jdbi
    ) {
        super(config, validator, jdbi);
        this.service = new ProfileService(jdbi);
    }

    @POST
    public Response update(ProfileRequest request) {

        Response validation =
            validateRequest(request, validator.validate(request));
        if (validation != null) return validation;

        service.update(request);

        return Response.ok(
            new ApiResponse<>(true, "Profile updated", null)
        ).build();
    }
}
