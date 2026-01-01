package com.example.portfolio.api.resume;

import com.example.portfolio.api.enums.CrudAction;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CertificationRequest {

    @NotNull
    private CrudAction action;

    // required for UPDATE / DELETE
    private Long id;

    private String title;
    private String platform;
    private String year;
    private String image;
    private String verify;

    // getters & setters
}
