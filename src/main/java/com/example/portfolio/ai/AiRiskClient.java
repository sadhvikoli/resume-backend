package com.example.portfolio.ai;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

public class AiRiskClient {

    private static final String AI_URL = "http://localhost:9000/risk-score";

    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public AiRiskResponse checkRisk(AiRiskRequest request) {

        try {
            String json = mapper.writeValueAsString(request);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(AI_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

            HttpResponse<String> response =
                client.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            return mapper.readValue(response.body(), AiRiskResponse.class);

        } catch (Exception e) {
            // If AI fails, fail open (important!)
            return AiRiskResponse.allow("AI unavailable");
        }
    }
}
