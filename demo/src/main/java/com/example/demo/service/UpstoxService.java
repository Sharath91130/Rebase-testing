package com.example.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class UpstoxService {



    @Value("${upstox.api.accses-token}")
    private String baseUrl;

    @Value("${spring.application.name")
    private String accessToken;

    public String getBaseUrl() {
        return baseUrl;
    }

    public String getAccessToken() {
        return accessToken;
    }

    // Example method using the properties
    public String getUpstoxInfo() {
        return """
            🔹 Base URL: %s
            🔹 Access Token: %s
            """.formatted(baseUrl, accessToken);
    }
}
