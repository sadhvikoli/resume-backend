package com.example.portfolio.db.model;

import java.util.List;
import lombok.Data;

@Data
public class SkillCategory {
            private Long id;
    private String category;
    private List<Skill> items;
}
