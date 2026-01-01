package com.example.portfolio.db.join;

import lombok.Data;

@Data
public class SkillJoinRow {
    private Long id;
    private String category;
    private String name;
    private int level;
}
