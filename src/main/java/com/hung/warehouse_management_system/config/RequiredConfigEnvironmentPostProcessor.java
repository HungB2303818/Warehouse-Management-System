package com.hung.warehouse_management_system.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.EnvironmentPostProcessor;
import org.springframework.core.Ordered;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.util.PlaceholderResolutionException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Fails the boot sequence when a property that has no default is still unresolved.
 * Without this, an unset env var surfaces as an obscure Hibernate or bean error.
 */
public class RequiredConfigEnvironmentPostProcessor implements EnvironmentPostProcessor, Ordered {

    private static final Map<String, String> REQUIRED = new LinkedHashMap<>();

    static {
        REQUIRED.put("spring.datasource.url", "DB_URL");
        REQUIRED.put("spring.datasource.username", "DB_USERNAME");
        REQUIRED.put("spring.datasource.password", "DB_PASSWORD");
        REQUIRED.put("app.jwt.secret", "JWT_SECRET");
        REQUIRED.put("app.cors.allowed-origins", "CORS_ALLOWED_ORIGINS");
    }

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        List<String> missing = new ArrayList<>();

        REQUIRED.forEach((property, envVar) -> {
            if (isMissing(environment, property)) {
                missing.add(property + "  (env: " + envVar + ")");
            }
        });

        if (missing.isEmpty()) {
            return;
        }

        String activeProfile = environment.getProperty("spring.profiles.active",
                environment.getProperty("spring.profiles.default", "<none>"));

        throw new IllegalStateException(
                "Missing required configuration for profile '" + activeProfile + "':\n  - "
                        + String.join("\n  - ", missing)
                        + "\n\nProvide these as environment variables, or copy .env.example to .env and load it:\n"
                        + "  set -a && source .env && set +a");
    }

    /**
     * Resolves through the full chain (env vars, relaxed binding, config data).
     * An unset variable makes the resolver throw, which is exactly the "missing" case.
     */
    private boolean isMissing(ConfigurableEnvironment environment, String name) {
        try {
            String value = environment.getProperty(name);
            return value == null || value.isBlank();
        } catch (PlaceholderResolutionException ex) {
            return true;
        }
    }

    @Override
    public int getOrder() {
        // After ConfigDataEnvironmentPostProcessor so application-*.properties are loaded.
        return Ordered.HIGHEST_PRECEDENCE + 100;
    }
}
