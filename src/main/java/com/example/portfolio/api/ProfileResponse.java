package com.example.portfolio.api;

import lombok.Data;

@Data
public class ProfileResponse {
    private String name;
    private String headline;
    private String intro;

    private String email;
    private String github;
    private String linkedin;
    private String location;

    private String photo;
}
