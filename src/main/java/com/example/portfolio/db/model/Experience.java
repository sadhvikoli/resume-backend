package com.example.portfolio.db.model;

import java.util.List;
import lombok.Data;

@Data
public class Experience {
        private Long experienceId;
    private String role;
    private String company;
    private String duration;
    private String description;
    private List<ExperiencePoints> items;
}
