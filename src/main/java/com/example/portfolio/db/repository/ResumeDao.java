package com.example.portfolio.db.repository;

import java.util.List;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.config.RegisterBeanMappers;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.UseRowReducer;

import com.example.portfolio.db.model.*;
import com.example.portfolio.db.reducer.*;

@RegisterBeanMappers({
    @RegisterBeanMapper(Education.class),
    @RegisterBeanMapper(Experience.class),
    @RegisterBeanMapper(SkillCategory.class),
    @RegisterBeanMapper(Project.class),
    @RegisterBeanMapper(Certification.class)
})
public interface ResumeDao {

    @SqlQuery("""
        SELECT
            e.id          AS education_id,
            e.degree      AS degree,
            e.institution AS institution,
            e.year_range  AS yearRange,
            ep.point      AS point
        FROM education e
        LEFT JOIN education_points ep
            ON ep.education_id = e.id
           AND ep.is_active = true
        WHERE e.is_active = true
        ORDER BY e.id, ep.id
    """)
    @UseRowReducer(EducationReducer.class)
    List<Education> getEducation();

    @SqlQuery("""
        SELECT
            e.id                AS experience_id,
            e.role              AS role,
            e.company           AS company,
            e.duration          AS duration,
            e.main_description  AS description,
            ep.point            AS point
        FROM experience e
        LEFT JOIN experience_points ep
            ON ep.experience_id = e.id
           AND ep.is_active = true
        WHERE e.is_active = true
        ORDER BY e.id, ep.id
    """)
    @UseRowReducer(ExperienceReducer.class)
    List<Experience> getExperience();

    @SqlQuery("""
        SELECT
            sc.id       AS category_id,
            sc.category AS category,
            s.name      AS name,
            s.level     AS level
        FROM skill_category sc
        LEFT JOIN skills s
            ON s.category_id = sc.id
           AND s.is_active = true
        WHERE sc.is_active = true
        ORDER BY sc.id, s.id
    """)
    @UseRowReducer(SkillCategoryReducer.class)
    List<SkillCategory> getSkillCategories();

    @SqlQuery("""
   SELECT
    p.id             AS project_id,
    p.title          AS title,
    p.short_desc     AS short_desc,
    p.description    AS description,
    p.github_url     AS github,
    p.live_url       AS live,
    pt.tech          AS tech
FROM projects p
LEFT JOIN project_tech pt
    ON pt.project_id = p.id
   AND pt.is_active = true
WHERE p.is_active = true
ORDER BY p.id;

""")
@UseRowReducer(ProjectReducer.class)
List<Project> getProjects();


    @SqlQuery("""
        SELECT id, title, platform, year,
               image_url AS imageUrl, verify_url AS verifyUrl, is_active AS isActive
        FROM certifications
        WHERE is_active = true
        ORDER BY id
    """)
    List<Certification> getCertifications();

    
}
