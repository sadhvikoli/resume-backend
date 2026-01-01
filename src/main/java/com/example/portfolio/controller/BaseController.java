package com.example.portfolio.controller;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import jakarta.ws.rs.core.Response;

import java.util.Set;

import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.PortfolioConfiguration;
import com.example.portfolio.api.ApiResponse;


public abstract class BaseController {

    protected final PortfolioConfiguration configuration;
    protected final Validator validator;
    protected final Jdbi jdbi;

    protected BaseController(PortfolioConfiguration configuration,
                             Validator validator,
                             Jdbi jdbi) {
        this.configuration = configuration;
        this.validator = validator;
        this.jdbi = jdbi;
    }

    protected <T> Response validateRequest(
            T request,
            Set<ConstraintViolation<T>> violations
    ) {
        if (!violations.isEmpty()) {
            String errorMessage = violations.stream()
                    .map(ConstraintViolation::getMessage)
                    .findFirst()
                    .orElse("Invalid request");

            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ApiResponse<>(false, errorMessage, null))
                    .build();
        }
        return null;
    }

}
