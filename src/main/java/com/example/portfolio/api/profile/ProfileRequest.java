package com.example.portfolio.api.profile;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProfileRequest {

    @NotBlank
    private String name;

    private String headline;
    private String intro;
    private String email;
    private String github;
    private String linkedin;
    private String location;
    private String photo;

}
