package com.example.portfolio.ai;

import com.example.portfolio.cache.RedisClientProvider;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.lettuce.core.api.sync.RedisCommands;

public class AiRiskCacheService {

    private static final int TTL_SECONDS = 300; // 5 minutes
    private static final ObjectMapper mapper = new ObjectMapper();

    public static AiRiskResponse get(String email, String ip) {
        RedisCommands<String, String> redis =
            RedisClientProvider.commands();

        String key = key(email, ip);
        String value = redis.get(key);

        if (value == null) return null;

        try {
            return mapper.readValue(value, AiRiskResponse.class);
        } catch (Exception e) {
            return null; // fail open
        }
    }

    public static void put(String email, String ip, AiRiskResponse response) {
        try {
            RedisCommands<String, String> redis =
                RedisClientProvider.commands();

            String key = key(email, ip);
            String json = mapper.writeValueAsString(response);

            redis.setex(key, TTL_SECONDS, json);
        } catch (Exception ignored) {}
    }

    private static String key(String email, String ip) {
        return "risk:" + email + ":" + ip;
    }
}
