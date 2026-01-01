package com.example.portfolio.api.resume;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

import com.example.portfolio.api.enums.CrudAction;

@Data 
public class ProjectRequest {

    @NotNull
 private CrudAction action;

    private Long id;

    private String title;

    private String shortDesc;
    private String description;
    private String github;
    private String live;

    private List<String> tech;

}
