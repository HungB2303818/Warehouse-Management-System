package com.hung.warehouse_management_system.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "app.cors")
public record CorsProperties(List<String> allowedOrigins) {
    public CorsProperties {
        allowedOrigins = allowedOrigins == null
                ? List.of()
                : allowedOrigins.stream()
                        .map(String::trim)
                        .filter(s -> !s.isBlank())
                        .map(s -> s.length() > 1 && s.endsWith("/") ? s.replaceAll("/+$", "") : s)
                        .toList();
    }
}
