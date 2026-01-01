package com.example.portfolio.controller;

import jakarta.validation.Validator;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.PortfolioConfiguration;
import com.example.portfolio.api.ApiResponse;
import com.example.portfolio.api.resume.CertificationRequest;
import com.example.portfolio.service.CertificationService;

@Path("/api/admin/certifications")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CertificationController extends BaseController {

    private final CertificationService service;

    public CertificationController(
        PortfolioConfiguration config,
        Validator validator,
        Jdbi jdbi
    ) {
        super(config, validator, jdbi);
        this.service = new CertificationService(jdbi);
    }

    @POST
    public Response save(CertificationRequest request) {

        Response validation =
            validateRequest(request, validator.validate(request));
        if (validation != null) return validation;

        service.handle(request);

        return Response.ok(
            new ApiResponse<>(true, "Certification updated", null)
        ).build();
    }
}
