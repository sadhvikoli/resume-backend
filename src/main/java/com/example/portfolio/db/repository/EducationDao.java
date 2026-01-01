package com.example.portfolio.db.repository;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

public interface EducationDao {

    /* ---------------- EDUCATION ---------------- */

    @SqlUpdate("""
        INSERT INTO education
        (degree, institution, year_range, is_active)
        VALUES (:degree, :institution, :year, 1)
    """)
    @GetGeneratedKeys("id")
    Long insertEducation(
        @Bind("degree") String degree,
        @Bind("institution") String institution,
        @Bind("year") String year
    );

    @SqlUpdate("""
        UPDATE education
        SET degree = :degree,
            institution = :institution,
            year_range = :year
        WHERE id = :id
    """)
    void updateEducation(
        @Bind("id") Long id,
        @Bind("degree") String degree,
        @Bind("institution") String institution,
        @Bind("year") String year
    );

    @SqlUpdate("""
        UPDATE education
        SET is_active = 0
        WHERE id = :id
    """)
    void softDeleteEducation(@Bind("id") Long id);

    /* ---------------- POINTS ---------------- */

    @SqlUpdate("""
        INSERT INTO education_points
        (education_id, point, is_active)
        VALUES (:educationId, :point, 1)
    """)
    void insertPoint(
        @Bind("educationId") Long educationId,
        @Bind("point") String point
    );

    @SqlUpdate("""
        UPDATE education_points
        SET is_active = 0
        WHERE education_id = :educationId
    """)
    void deactivatePoints(@Bind("educationId") Long educationId);
}
