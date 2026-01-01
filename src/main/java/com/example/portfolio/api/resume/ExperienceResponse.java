package com.example.portfolio.api.resume;

import java.util.List;
import lombok.Data;

@Data
public class ExperienceResponse {
    private Long id;
    private String role;
    private String company;
    private String duration;
    private Description description;

    @Data
    public static class Description {
        private String main;
        private List<String> points;
    }
}
