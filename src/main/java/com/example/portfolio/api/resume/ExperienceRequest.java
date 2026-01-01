package com.example.portfolio.api.resume;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

import com.example.portfolio.api.enums.CrudAction;

@Data
public class ExperienceRequest {

  @NotNull
 private CrudAction action;
    private Long id;

    private String role;
    private String company;
    private String duration;
    private String mainDescription;

    private List<String> points;

    /* getters & setters */
}
