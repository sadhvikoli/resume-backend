package com.example.portfolio.db.repository;

import org.jdbi.v3.sqlobject.statement.*;
import org.jdbi.v3.sqlobject.customizer.Bind;

public interface SkillDao {

    /* ---------- CATEGORY ---------- */

    @SqlUpdate("""
        INSERT INTO skill_category (category, is_active)
        VALUES (:category, 1)
    """)
    @GetGeneratedKeys
    long insertCategory(@Bind("category") String category);

    @SqlUpdate("""
        UPDATE skill_category
        SET category = :category
        WHERE id = :id
    """)
    void updateCategory(
        @Bind("id") long id,
        @Bind("category") String category
    );

    @SqlUpdate("""
        UPDATE skill_category
        SET is_active = 0
        WHERE id = :id
    """)
    void softDeleteCategory(@Bind("id") long id);

    /* ---------- SKILLS ---------- */

    @SqlUpdate("""
        INSERT INTO skills (category_id, name, level, is_active)
        VALUES (:categoryId, :name, :level, 1)
    """)
    void insertItem(
        @Bind("categoryId") long categoryId,
        @Bind("name") String name,
        @Bind("level") int level
    );

    @SqlUpdate("""
        UPDATE skills
        SET is_active = 0
        WHERE category_id = :categoryId
    """)
    void deactivateItems(@Bind("categoryId") long categoryId);
}
