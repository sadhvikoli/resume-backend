package com.example.portfolio.db.model;

import java.util.List;
import lombok.Data;

@Data
public class Education {
    private long educationId;
    private String degree;
    private String institution;
    private String yearRange;
    private List<EducationPoints> points;
}
