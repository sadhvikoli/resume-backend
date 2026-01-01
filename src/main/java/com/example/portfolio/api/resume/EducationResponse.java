package com.example.portfolio.api.resume;

import java.util.List;
import lombok.Data;

@Data
public class EducationResponse {
    private Long id;
    private String degree;
    private String institution;
    private String year;
    private Description description;

    @Data
    public static class Description {
        private List<String> points;
    }
}
