package com.example.portfolio.security;

import jakarta.ws.rs.core.SecurityContext;
import java.security.Principal;

public class JwtSecurityContext implements SecurityContext {

    private final String adminId;

    public JwtSecurityContext(String adminId) {
        this.adminId = adminId;
    }

    @Override
    public Principal getUserPrincipal() {
        return () -> adminId;
    }

    @Override
    public boolean isUserInRole(String role) {
        return true;
    }

    @Override
    public boolean isSecure() {
        return false;
    }

    @Override
    public String getAuthenticationScheme() {
        return "Bearer";
    }
}
