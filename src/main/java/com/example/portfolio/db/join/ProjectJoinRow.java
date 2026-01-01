package com.example.portfolio.db.join;

import lombok.Data;

@Data
public class ProjectJoinRow {
    private Long projectId;
    private String title;
    private String shortDesc;
    private String description;
    private String github;
    private String live;
    private String tech;
}
