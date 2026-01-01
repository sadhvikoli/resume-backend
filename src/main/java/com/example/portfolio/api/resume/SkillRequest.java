package com.example.portfolio.api.resume;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

import com.example.portfolio.api.enums.CrudAction;

@Data
public class SkillRequest {

     @NotNull
 private CrudAction action;
    private Long id; // category id (for UPDATE / DELETE)

    private String category;

    private List<SkillItem> items;

    @Data
    public static class SkillItem {
        private String name;
        private int level;

    }
}
