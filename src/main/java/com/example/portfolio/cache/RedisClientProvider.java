package com.example.portfolio.cache;

import io.lettuce.core.RedisClient;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;

public class RedisClientProvider {

    private static final RedisClient client =
        RedisClient.create("redis://localhost:6379");

    private static final StatefulRedisConnection<String, String> connection =
        client.connect();

    public static RedisCommands<String, String> commands() {
        return connection.sync();
    }
}
