package com.example.portfolio.controller;

import jakarta.validation.Validator;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.PortfolioConfiguration;
import com.example.portfolio.api.ApiResponse;
import com.example.portfolio.api.resume.ExperienceRequest;
import com.example.portfolio.service.ExperienceService;

@Path("/api/admin/experience")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ExperienceController extends BaseController {

    private final ExperienceService service;

    public ExperienceController(
        PortfolioConfiguration config,
        Validator validator,
        Jdbi jdbi
    ) {
        super(config, validator, jdbi);
        this.service = new ExperienceService(jdbi);
    }

    @POST
    public Response save(ExperienceRequest request) {

        Response validation =
            validateRequest(request, validator.validate(request));
        if (validation != null) return validation;

        service.handle(request);

        return Response.ok(
            new ApiResponse<>(true, "Experience updated", null)
        ).build();
    }
}
