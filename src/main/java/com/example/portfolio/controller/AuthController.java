package com.example.portfolio.controller;

import jakarta.validation.Validator;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jdbi.v3.core.Jdbi;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.core.Context;

import com.example.portfolio.PortfolioConfiguration;
import com.example.portfolio.api.ApiResponse;
import com.example.portfolio.core.validations.AuthSchema;
import com.example.portfolio.service.AuthService;
import com.example.portfolio.service.LoginResult;

@Path("/api/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthController extends BaseController {

    private final AuthService authService;

    public AuthController(
            PortfolioConfiguration config,
            Validator validator,
            Jdbi jdbi
    ) {
        super(config, validator, jdbi);
        this.authService = new AuthService(config, jdbi);
    }

    @POST
    @Path("/login")
    public Response login(
            AuthSchema.Login request,
            @Context HttpServletRequest http
    ) {

        Response validation =
            validateRequest(request, validator.validate(request));
        if (validation != null) return validation;

        // ✅ Correct IP resolution (proxy-safe)
        String ip = getClientIp(http);
        String ua = http.getHeader("User-Agent");

        LoginResult result = authService.login(
            request.getEmail(),
            request.getPassword(),
            ip,
            ua
        );

        switch (result.getStatus()) {

            case TOO_MANY_ATTEMPTS:
                return Response.status(429)
                    .entity(new ApiResponse<>(
                        false,
                        "Too many login attempts. Try again later.",
                        null
                    ))
                    .build();

            case INVALID_CREDENTIALS:
                return Response.status(Response.Status.UNAUTHORIZED)
                    .entity(new ApiResponse<>(
                        false,
                        "Invalid credentials",
                        null
                    ))
                    .build();

            case SUCCESS:
                return Response.ok(
                    new ApiResponse<>(
                        true,
                        "Login successful",
                        result.getToken()
                    )
                ).build();

            default:
                return Response.serverError().build();
        }
    }

    @POST
    @Path("/insert")
    public Response insert(AuthSchema.Insert request) {

        Response validation =
            validateRequest(request, validator.validate(request));
        if (validation != null) return validation;

        authService.insertAdmin(
            request.getEmail(),
            request.getPassword()
        );

        return Response.ok(
            new ApiResponse<>(true, "Admin inserted", null)
        ).build();
    }

    /**
     * Extract real client IP (works behind proxies / LB)
     */
    private String getClientIp(HttpServletRequest request) {

        String xff = request.getHeader("X-Forwarded-For");

        if (xff != null && !xff.isBlank()) {
            return xff.split(",")[0].trim();
        }

        return request.getRemoteAddr();
    }
}
