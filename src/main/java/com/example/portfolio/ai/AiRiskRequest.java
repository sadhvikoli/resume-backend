package com.example.portfolio.ai;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AiRiskRequest {
    private String email;
    private String ip_address;
    private String user_agent;
    private int failed_count_last_10m;
    private int failed_count_email_ip_last_10m;
}
