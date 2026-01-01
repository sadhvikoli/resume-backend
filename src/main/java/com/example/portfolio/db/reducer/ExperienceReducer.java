package com.example.portfolio.db.reducer;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Stream;

import org.jdbi.v3.core.result.RowReducer;
import org.jdbi.v3.core.result.RowView;

import com.example.portfolio.db.model.Experience;
import com.example.portfolio.db.model.ExperiencePoints;

public class ExperienceReducer implements RowReducer<Map<Long, Experience>, Experience> {

    @Override
    public Map<Long, Experience> container() {
        return new LinkedHashMap<>();
    }

    @Override
    public void accumulate(Map<Long, Experience> map, RowView rowView) {

        Long experienceId = rowView.getColumn("experience_id", Long.class);

        Experience exp = map.computeIfAbsent(experienceId, id -> {
            Experience e = new Experience();
            e.setExperienceId(rowView.getColumn("experience_id", Long.class));
            e.setRole(rowView.getColumn("role", String.class));
            e.setCompany(rowView.getColumn("company", String.class));
            e.setDuration(rowView.getColumn("duration", String.class));
            e.setDescription(rowView.getColumn("description", String.class)); // main text
            e.setItems(new ArrayList<>());
            return e;
        });

        String point = rowView.getColumn("point", String.class);
        if (point != null && !point.isBlank()) {
            ExperiencePoints p = new ExperiencePoints();
            p.setPoint(point);
            exp.getItems().add(p);
        }
    }

    @Override
    public Stream<Experience> stream(Map<Long, Experience> map) {
        return map.values().stream();
    }
}
