package com.example.portfolio.db.repository;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

public interface ProjectDao {

    /* -------- PROJECT -------- */

    @SqlUpdate("""
        INSERT INTO projects
        (title, short_desc, description, github_url, live_url, is_active)
        VALUES (:title, :shortDesc, :description, :github, :live, 1)
    """)
    @GetGeneratedKeys
    long insert(@BindBean ProjectRow row);

    @SqlUpdate("""
    UPDATE projects SET
        title = :title,
        short_desc = :shortDesc,
        description = :description,
        github_url = :githubUrl,
        live_url = :liveUrl
    WHERE id = :id
""")
void update(@BindBean ProjectRow project);


    @SqlUpdate("""
        UPDATE projects SET is_active = 0 WHERE id = :id
    """)
    void softDelete(@Bind("id") long id);

    /* -------- TECH -------- */

    @SqlUpdate("""
        UPDATE project_tech SET is_active = 0 WHERE project_id = :projectId
    """)
    void deactivateTech(@Bind("projectId") long projectId);

    @SqlUpdate("""
        INSERT INTO project_tech (project_id, tech, is_active)
        VALUES (:projectId, :tech, 1)
    """)
    void insertTech(
        @Bind("projectId") long projectId,
        @Bind("tech") String tech
    );
}
