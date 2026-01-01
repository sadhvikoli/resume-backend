package com.example.portfolio.db.repository;

import lombok.Data;

@Data
public class ProjectRow {
    private Long id;
    private String title;
    private String shortDesc;
    private String description;
    private String githubUrl;
    private String liveUrl;
}
