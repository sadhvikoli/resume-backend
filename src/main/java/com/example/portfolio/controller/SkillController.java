package com.example.portfolio.controller;

import com.example.portfolio.PortfolioConfiguration;
import com.example.portfolio.api.ApiResponse;
import com.example.portfolio.api.resume.SkillRequest;
import com.example.portfolio.service.SkillService;
import jakarta.validation.Validator;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jdbi.v3.core.Jdbi;

@Path("/api/admin/skills")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SkillController extends BaseController {

    private final SkillService service;

    public SkillController(
        PortfolioConfiguration config,
        Validator validator,
        Jdbi jdbi
    ) {
        super(config, validator, jdbi);
        this.service = new SkillService(jdbi);
    }

    @POST
    public Response save(SkillRequest request) {

        Response validation =
            validateRequest(request, validator.validate(request));
        if (validation != null) return validation;

        service.handle(request);

        return Response.ok(
            new ApiResponse<>(true, "Skills updated", null)
        ).build();
    }
}
