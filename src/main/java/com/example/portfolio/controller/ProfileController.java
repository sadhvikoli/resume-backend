package com.example.portfolio.controller;

import jakarta.validation.Validator;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.PortfolioConfiguration;
import com.example.portfolio.api.ApiResponse;
import com.example.portfolio.api.ProfileResponse;
import com.example.portfolio.service.ProfileService;

@Path("/api/profile")
@Produces(MediaType.APPLICATION_JSON)
public class ProfileController extends BaseController {

    private final ProfileService profileService;

    public ProfileController(
        PortfolioConfiguration config,
        Validator validator,
        Jdbi jdbi
    ) {
        super(config, validator, jdbi);
        this.profileService = new ProfileService(jdbi);
    }

    @GET
    public Response getProfile() {

        ProfileResponse profile = profileService.getProfile();

        return Response.ok(
            new ApiResponse<>(
                true,
                "Profile fetched successfully",
                profile
            )
        ).build();
    }
}
