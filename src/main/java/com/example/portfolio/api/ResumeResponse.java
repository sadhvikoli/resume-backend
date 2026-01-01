package com.example.portfolio.api;

import java.util.List;
import lombok.Data;
import com.example.portfolio.api.resume.*;

@Data
public class ResumeResponse {
    private List<EducationResponse> education;
    private List<ExperienceResponse> experience;
    private List<?> skills;
    private List<ProjectResponse> projects;
    private List<CertificationResponse> certifications;
}
