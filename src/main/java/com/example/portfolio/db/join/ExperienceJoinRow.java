package com.example.portfolio.db.join;

import lombok.Data;

@Data
public class ExperienceJoinRow {
    private Long experienceId;
    private String role;
    private String company;
    private String duration;
    private String description;
    private String point;
}
