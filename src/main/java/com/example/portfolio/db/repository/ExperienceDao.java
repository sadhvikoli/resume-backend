package com.example.portfolio.db.repository;

import org.jdbi.v3.core.Jdbi;
import java.util.List;

public class ExperienceDao {

    private final Jdbi jdbi;

    public ExperienceDao(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public void insert(
        String role,
        String company,
        String duration,
        String main,
        List<String> points
    ) {
        jdbi.useTransaction(handle -> {

            long id = handle.createUpdate("""
                INSERT INTO experience (role, company, duration, main_description, is_active)
                VALUES (:role, :company, :duration, :main, 1)
            """)
            .bind("role", role)
            .bind("company", company)
            .bind("duration", duration)
            .bind("main", main)
            .executeAndReturnGeneratedKeys("id")
            .mapTo(Long.class)
            .one();

            insertPoints(handle, id, points);
        });
    }

    public void update(
        Long id,
        String role,
        String company,
        String duration,
        String main,
        List<String> points
    ) {
        jdbi.useTransaction(handle -> {

            handle.createUpdate("""
                UPDATE experience
                SET role=:role,
                    company=:company,
                    duration=:duration,
                    main_description=:main
                WHERE id=:id
            """)
            .bind("id", id)
            .bind("role", role)
            .bind("company", company)
            .bind("duration", duration)
            .bind("main", main)
            .execute();

            handle.createUpdate("""
                UPDATE experience_points
                SET is_active = 0
                WHERE experience_id = :id
            """)
            .bind("id", id)
            .execute();

            insertPoints(handle, id, points);
        });
    }

    public void delete(Long id) {
        jdbi.useTransaction(handle -> {
            handle.createUpdate("""
                UPDATE experience SET is_active = 0 WHERE id = :id
            """).bind("id", id).execute();

            handle.createUpdate("""
                UPDATE experience_points SET is_active = 0 WHERE experience_id = :id
            """).bind("id", id).execute();
        });
    }

    private void insertPoints(
        org.jdbi.v3.core.Handle handle,
        Long experienceId,
        List<String> points
    ) {
        if (points == null) return;

        for (String p : points) {
            handle.createUpdate("""
                INSERT INTO experience_points (experience_id, point, is_active)
                VALUES (:eid, :point, 1)
            """)
            .bind("eid", experienceId)
            .bind("point", p)
            .execute();
        }
    }
}
