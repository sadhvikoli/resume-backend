package com.example.portfolio.controller;

import jakarta.validation.Validator;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.PortfolioConfiguration;
import com.example.portfolio.api.ApiResponse;
import com.example.portfolio.api.ResumeResponse;
import com.example.portfolio.service.ResumeService;

@Path("/api/resume")
@Produces(MediaType.APPLICATION_JSON)
public class ResumeController extends BaseController {

    private final ResumeService resumeService;

    public ResumeController(
        PortfolioConfiguration config,
        Validator validator,
        Jdbi jdbi
    ) {
        super(config, validator, jdbi);
        this.resumeService = new ResumeService(jdbi);
    }

    @GET
    public Response getResume() {

        ResumeResponse resume = resumeService.getResume();

        return Response.ok(
            new ApiResponse<>(
                true,
                "Resume fetched successfully",
                resume
            )
        ).build();
    }
}
