package com.example.portfolio.db.repository;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

public interface CertificationDao {

    @SqlUpdate("""
        INSERT INTO certifications
        (title, platform, year, image_url, verify_url)
        VALUES (:title, :platform, :year, :image, :verify)
    """)
    void insert(
        @Bind("title") String title,
        @Bind("platform") String platform,
        @Bind("year") String year,
        @Bind("image") String image,
        @Bind("verify") String verify
    );

    @SqlUpdate("""
        UPDATE certifications
        SET title = :title,
            platform = :platform,
            year = :year,
            image_url = :image,
            verify_url = :verify
        WHERE id = :id
    """)
    void update(
        @Bind("id") Long id,
        @Bind("title") String title,
        @Bind("platform") String platform,
        @Bind("year") String year,
        @Bind("image") String image,
        @Bind("verify") String verify
    );

    @SqlUpdate("""
        UPDATE certifications
        SET is_active = false
        WHERE id = :id
    """)
    void delete(@Bind("id") Long id);
}
