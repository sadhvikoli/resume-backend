package com.example.portfolio.service;

public class LoginResult {

    public enum Status {
        SUCCESS,
        INVALID_CREDENTIALS,
        TOO_MANY_ATTEMPTS
    }

    private final Status status;
    private final String token;

    private LoginResult(Status status, String token) {
        this.status = status;
        this.token = token;
    }

    public static LoginResult success(String token) {
        return new LoginResult(Status.SUCCESS, token);
    }

    public static LoginResult invalid() {
        return new LoginResult(Status.INVALID_CREDENTIALS, null);
    }

    public static LoginResult blocked() {
        return new LoginResult(Status.TOO_MANY_ATTEMPTS, null);
    }

    public Status getStatus() {
        return status;
    }

    public String getToken() {
        return token;
    }
}
