package com.example.portfolio.db.reducer;

import java.util.*;
import java.util.stream.Stream;

import org.jdbi.v3.core.result.RowReducer;
import org.jdbi.v3.core.result.RowView;

import com.example.portfolio.db.model.Project;

public class ProjectReducer
        implements RowReducer<Map<Long, Project>, Project> {

    @Override
    public Map<Long, Project> container() {
        return new LinkedHashMap<>();
    }

    @Override
    public void accumulate(
            Map<Long, Project> map,
            RowView rowView
    ) {
        Long projectId = rowView.getColumn("project_id", Long.class);

        Project project = map.computeIfAbsent(projectId, id -> {
            Project p = new Project();
            p.setProjectId(projectId);
            p.setTitle(rowView.getColumn("title", String.class));
            p.setShortDesc(rowView.getColumn("short_desc", String.class));
            p.setDescription(rowView.getColumn("description", String.class));
            p.setGithub(rowView.getColumn("github", String.class));
            p.setLive(rowView.getColumn("live", String.class));
            p.setTech(new ArrayList<>());
            return p;
        });

        String tech = rowView.getColumn("tech", String.class);
        if (tech != null) {
            project.getTech().add(tech);
        }
    }

    @Override
    public Stream<Project> stream(Map<Long, Project> map) {
        return map.values().stream();
    }
}
