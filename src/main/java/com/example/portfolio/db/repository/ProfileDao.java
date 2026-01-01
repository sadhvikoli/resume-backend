package com.example.portfolio.db.repository;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import com.example.portfolio.db.model.Profile;

@RegisterBeanMapper(Profile.class) // 👈 THIS IS THE FIX
public interface ProfileDao {

    @SqlQuery("""
        SELECT
            name,
            headline,
            intro,
            email,
            github_url   AS githubUrl,
            linkedin_url AS linkedinUrl,
            location,
            photo_url    AS photoUrl
        FROM profile
        WHERE is_active = true
        LIMIT 1
    """)
    Profile getProfile();

    @SqlUpdate("""
        UPDATE profile SET
            name = :name,
            headline = :headline,
            intro = :intro,
            email = :email,
            github_url = :github,
            linkedin_url = :linkedin,
            location = :location,
            photo_url = :photo,
            updated_at = NOW()
        WHERE is_active = 1
    """)
    void update(
        String name,
        String headline,
        String intro,
        String email,
        String github,
        String linkedin,
        String location,
        String photo
    );
}
