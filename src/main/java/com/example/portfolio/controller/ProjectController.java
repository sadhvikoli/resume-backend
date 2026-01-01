package com.example.portfolio.controller;

import jakarta.validation.Validator;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.PortfolioConfiguration;
import com.example.portfolio.api.ApiResponse;
import com.example.portfolio.api.resume.ProjectRequest;
import com.example.portfolio.service.ProjectService;

@Path("/api/admin/projects")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ProjectController extends BaseController {

    private final ProjectService service;

    public ProjectController(
        PortfolioConfiguration config,
        Validator validator,
        Jdbi jdbi
    ) {
        super(config, validator, jdbi);
        this.service = new ProjectService(jdbi);
    }

    @POST
    public Response save(ProjectRequest request) {

        Response validation =
            validateRequest(request, validator.validate(request));
        if (validation != null) return validation;

        service.handle(request);

        return Response.ok(
            new ApiResponse<>(true, "Project updated", null)
        ).build();
    }
}
