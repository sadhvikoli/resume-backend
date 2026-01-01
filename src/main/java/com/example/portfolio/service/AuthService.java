package com.example.portfolio.service;

import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.PortfolioConfiguration;
import com.example.portfolio.db.model.AdminRecord;
import com.example.portfolio.db.repository.AdminDao;
import com.example.portfolio.db.repository.LoginAttemptDao;
import com.example.portfolio.security.JwtUtil;
import com.example.portfolio.security.PasswordUtil;
import com.example.portfolio.ai.*;

public class AuthService extends BaseService {

    private final JwtUtil jwtUtil;

    private static final int MAX_ATTEMPTS = 5;
    private static final int WINDOW_MINUTES = 15;

    public AuthService(PortfolioConfiguration config, Jdbi jdbi) {
        super(config, jdbi);
        this.jwtUtil = new JwtUtil(config.getJwtTokenSignature());
    }


public LoginResult login(
    String email,
    String password,
    String ipAddress,
    String userAgent
) {

    LoginAttemptDao attemptDao = jdbi.onDemand(LoginAttemptDao.class);
    AdminDao adminDao = jdbi.onDemand(AdminDao.class);

    // 1️⃣ Hard DB block
    int failures =
        attemptDao.countRecentFailuresByEmailAndIp(
            email, ipAddress, WINDOW_MINUTES);

    if (failures >= MAX_ATTEMPTS) {
        return LoginResult.blocked();
    }

    // 2️⃣ 🔥 Check Redis for AI decision
    AiRiskResponse cached =
        AiRiskCacheService.get(email, ipAddress);

    if (cached != null && cached.isBlocked()) {
        return LoginResult.blocked();
    }

    // 3️⃣ Call AI only if not cached
    if (cached == null) {
        int ipFailures =
            attemptDao.countRecentFailuresByIp(ipAddress, 10);

        int emailIpFailures =
            attemptDao.countRecentFailuresByEmailAndIp(
                email, ipAddress, 10);

        AiRiskRequest aiRequest = new AiRiskRequest(
            email,
            ipAddress,
            userAgent,
            ipFailures,
            emailIpFailures
        );

        AiRiskClient aiClient = new AiRiskClient();
        AiRiskResponse aiResponse =
            aiClient.checkRisk(aiRequest);

        // Cache AI decision
        AiRiskCacheService.put(email, ipAddress, aiResponse);

        if (aiResponse.isBlocked()) {
            return LoginResult.blocked();
        }
    }

    // 4️⃣ Normal auth
    AdminRecord admin = adminDao.findAdmin(email);
    if (admin == null) {
        attemptDao.insert(email, ipAddress, userAgent, false);
        return LoginResult.invalid();
    }

    if (!PasswordUtil.matches(password, admin.getPassword())) {
        attemptDao.insert(email, ipAddress, userAgent, false);
        return LoginResult.invalid();
    }

    attemptDao.insert(email, ipAddress, userAgent, true);

    return LoginResult.success(
        jwtUtil.generateToken(admin.getId().toString())
    );
}

    public void insertAdmin(String email, String rawPassword) {
        String hashedPassword = PasswordUtil.hash(rawPassword);
        AdminDao dao = jdbi.onDemand(AdminDao.class);
        dao.insertAdmin(email, hashedPassword);
    }
}
