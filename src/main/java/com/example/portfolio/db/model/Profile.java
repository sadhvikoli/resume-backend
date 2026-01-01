package com.example.portfolio.db.model;

import lombok.Data;

@Data
public class Profile {

    private String name;
    private String headline;
    private String intro;

    private String email;
    private String githubUrl;
    private String linkedinUrl;
    private String location;

    private String photoUrl;
}
