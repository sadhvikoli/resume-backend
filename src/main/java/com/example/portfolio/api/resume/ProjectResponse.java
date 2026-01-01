package com.example.portfolio.api.resume;

import java.util.List;
import lombok.Data;

@Data
public class ProjectResponse {
        private Long id;
    private String title;
    private String shortDesc;
    private String description;
    private List<String> tech;
    private String github;
    private String live;
}
