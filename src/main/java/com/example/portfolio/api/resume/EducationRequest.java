package com.example.portfolio.api.resume;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

import com.example.portfolio.api.enums.CrudAction;

@Data
public class EducationRequest {

    @NotNull
    private CrudAction action;

    private Long id;

    private String degree;
    private String institution;
    private String year;
    private List<String> points;

    // getters & setters
}
