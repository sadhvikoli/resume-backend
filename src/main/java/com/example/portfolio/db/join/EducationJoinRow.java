package com.example.portfolio.db.join;

import lombok.Data;

@Data
public class EducationJoinRow {
    private Long educationId;
    private String degree;
    private String institution;
    private String yearRange;
    private String point;
}
