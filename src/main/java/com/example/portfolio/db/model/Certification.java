package com.example.portfolio.db.model;

import lombok.Data;

@Data
public class Certification {
    private Long id;
    private String title;
    private String platform;
    private String year;
    private String imageUrl;
    private String verifyUrl;
}
