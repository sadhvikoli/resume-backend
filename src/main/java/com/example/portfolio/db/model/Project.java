package com.example.portfolio.db.model;

import java.util.List;
import lombok.Data;

@Data
public class Project {

    private Long projectId;
    private String title;
    private String shortDesc;
    private String description;
    private String github;
    private String live;

    // 👇 REQUIRED for reducer
    private List<String> tech;
}
