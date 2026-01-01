package com.example.portfolio.db.reducer;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Stream;

import org.jdbi.v3.core.result.RowReducer;
import org.jdbi.v3.core.result.RowView;

import com.example.portfolio.db.model.Skill;
import com.example.portfolio.db.model.SkillCategory;

public class SkillCategoryReducer implements RowReducer<Map<Long, SkillCategory>, SkillCategory> {

    @Override
    public Map<Long, SkillCategory> container() {
        return new LinkedHashMap<>();
    }

    @Override
    public void accumulate(Map<Long, SkillCategory> map, RowView rowView) {

        Long categoryId = rowView.getColumn("category_id", Long.class);

        SkillCategory cat = map.computeIfAbsent(categoryId, id -> {
            SkillCategory sc = new SkillCategory();
            sc.setId(categoryId);
            sc.setCategory(rowView.getColumn("category", String.class));
            sc.setItems(new ArrayList<>());
            return sc;
        });

        String name = rowView.getColumn("name", String.class);
        Integer level = rowView.getColumn("level", Integer.class);

        if (name != null && !name.isBlank()) {
            Skill s = new Skill();
            s.setName(name);
            s.setLevel(level == null ? 0 : level);
            cat.getItems().add(s);
        }
    }

    @Override
    public Stream<SkillCategory> stream(Map<Long, SkillCategory> map) {
        return map.values().stream();
    }
}
