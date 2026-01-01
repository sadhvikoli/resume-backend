package com.example.portfolio.security;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.SecurityContext;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.Provider;

import java.io.IOException;
import java.security.Principal;

@Provider
public class JwtAuthFilter implements ContainerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtAuthFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void filter(ContainerRequestContext request) throws IOException {

        // Protect only /api/admin/*
        if (!request.getUriInfo().getPath().startsWith("api/admin")) {
            return;
        }

        String authHeader = request.getHeaderString("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            abort(request);
            return;
        }

        String token = authHeader.substring("Bearer ".length());

        try {
            String adminId = jwtUtil.validateAndGetSubject(token);

            SecurityContext ctx = new SecurityContext() {
                @Override
                public Principal getUserPrincipal() {
                    return () -> adminId;
                }

                @Override public boolean isUserInRole(String role) { return true; }
                @Override public boolean isSecure() { return false; }
                @Override public String getAuthenticationScheme() { return "Bearer"; }
            };

            request.setSecurityContext(ctx);

        } catch (Exception e) {
            abort(request);
        }
    }

    private void abort(ContainerRequestContext request) {
        request.abortWith(
            Response.status(Response.Status.UNAUTHORIZED)
                .entity("Invalid or missing token")
                .build()
        );
    }
}
