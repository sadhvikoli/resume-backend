package com.example.portfolio.db.repository;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import com.example.portfolio.core.constants.Queries;

public interface LoginAttemptDao {

    @SqlUpdate("""
        INSERT INTO login_attempts
        (email, ip_address, user_agent, success)
        VALUES (:email, :ip, :agent, :success)
    """)
    void insert(
        @Bind("email") String email,
        @Bind("ip") String ipAddress,
        @Bind("agent") String userAgent,
        @Bind("success") boolean success
    );

    @SqlQuery(Queries.FAILED_ATTEMPTS_LAST_15_MIN)
    int failedAttempts(
        @Bind("email") String email,
        @Bind("ip") String ipAddress
    );

    @SqlQuery("""
        SELECT COUNT(*)
        FROM login_attempts
        WHERE email = :email
          AND success = false
          AND created_at >= NOW() - INTERVAL :minutes MINUTE
    """)
    int countRecentFailures(
        @Bind("email") String email,
        @Bind("minutes") int minutes
    );

    @SqlQuery("""
    SELECT COUNT(*)
    FROM login_attempts
    WHERE email = :email
      AND ip_address = :ip
      AND success = false
      AND created_at >= NOW() - INTERVAL :minutes MINUTE
""")
int countRecentFailuresByEmailAndIp(
    @Bind("email") String email,
    @Bind("ip") String ip,
    @Bind("minutes") int minutes
);

@SqlQuery("""
    SELECT COUNT(*)
    FROM login_attempts
    WHERE ip_address = :ip
      AND success = false
      AND created_at >= NOW() - INTERVAL :minutes MINUTE
""")
int countRecentFailuresByIp(
    @Bind("ip") String ip,
    @Bind("minutes") int minutes
);

}
