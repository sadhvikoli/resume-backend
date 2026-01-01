package com.example.portfolio.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ApiResponse<T> {

    private final boolean status;
    private final String message;
    private final T data;

    public ApiResponse(boolean status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    @JsonProperty
    public boolean getStatus() {
        return status;
    }

    @JsonProperty
    public String getMessage() {
        return message;
    }

    @JsonProperty
    public T getData() {
        return data;
    }
}
