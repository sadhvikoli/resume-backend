package com.example.portfolio.core.validations;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

public class AuthSchema {

    private AuthSchema() {}

    @Data
    public static class Login {

        @JsonProperty("email")
        @NotBlank(message = "Email is required")
        private String email;

        @JsonProperty("password")
        @NotBlank(message = "Password is required")
        private String password;
    }

    @Data
    public static class Insert {

        @JsonProperty("email")
        @NotBlank(message = "Email is required")
        private String email;

        @JsonProperty("password")
        @NotBlank(message = "Password is required")
        private String password;
    }

}
