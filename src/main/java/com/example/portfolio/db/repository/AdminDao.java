package com.example.portfolio.db.repository;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import com.example.portfolio.core.constants.Queries;
import com.example.portfolio.db.model.AdminRecord;

public interface AdminDao {

@SqlUpdate("""
        INSERT INTO users (email, password, role)
        VALUES (:email, :password, 'ADMIN')
    """)
    void insertAdmin(
        @Bind("email") String email,
        @Bind("password") String password
    );

@SqlQuery(Queries.ADMIN_LOGIN)
@RegisterBeanMapper(AdminRecord.class)
AdminRecord findAdmin(@Bind("email") String email);
}
