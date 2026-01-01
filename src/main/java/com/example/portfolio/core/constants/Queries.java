package com.example.portfolio.core.constants;

public class Queries {

    private Queries() {}

    public static final String ADMIN_LOGIN =
    "SELECT id, password FROM users WHERE email = :email AND role = 'ADMIN'";

    public static final String FAILED_ATTEMPTS_LAST_15_MIN =
        """
        SELECT COUNT(*)
        FROM login_attempts
        WHERE email = :email
          AND ip_address = :ip
          AND success = false
          AND created_at >= NOW() - INTERVAL 15 MINUTE
        """;

}
