package com.example.portfolio.api.resume;

import lombok.Data;

@Data
public class CertificationResponse {
    private Long id;
    private String title;
    private String platform;
    private String year;
    private String image;
    private String verify;
}
