package com.example.portfolio.db.reducer;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Stream;

import org.jdbi.v3.core.result.RowReducer;
import org.jdbi.v3.core.result.RowView;

import com.example.portfolio.db.model.Education;
import com.example.portfolio.db.model.EducationPoints;

public class EducationReducer implements RowReducer<Map<Long, Education>, Education> {

    @Override
    public Map<Long, Education> container() {
        return new LinkedHashMap<>();
    }

    @Override
    public void accumulate(Map<Long, Education> map, RowView rowView) {

        Long educationId = rowView.getColumn("education_id", Long.class);

        Education edu = map.computeIfAbsent(educationId, id -> {
            Education e = new Education();
                        e.setEducationId(rowView.getColumn("education_id", Long.class));
            e.setDegree(rowView.getColumn("degree", String.class));
            e.setInstitution(rowView.getColumn("institution", String.class));
            e.setYearRange(rowView.getColumn("yearRange", String.class));
            e.setPoints(new ArrayList<>());
            return e;
        });

        String point = rowView.getColumn("point", String.class);
        if (point != null && !point.isBlank()) {
            EducationPoints ep = new EducationPoints();
            ep.setPoint(point);
            edu.getPoints().add(ep);
        }
    }

    @Override
    public Stream<Education> stream(Map<Long, Education> map) {
        return map.values().stream();
    }
}
