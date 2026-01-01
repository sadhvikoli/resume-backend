package com.example.portfolio.ai;

import lombok.Data;

@Data
public class AiRiskResponse {

    private double risk_score;
    private String decision;
    private String reason;

    public static AiRiskResponse allow(String reason) {
        AiRiskResponse r = new AiRiskResponse();
        r.decision = "ALLOW";
        r.reason = reason;
        return r;
    }

    public boolean isBlocked() {
        return "BLOCK".equalsIgnoreCase(decision);
    }
}
