package com.hung.warehouse_management_system.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.cloudinary")
public record CloudinaryProperties(
        String cloudName,
        String apiKey,
        String apiSecret,
        String uploadFolder
) {
    private static final String DEFAULT_FOLDER = "warehouse/products";

    public CloudinaryProperties {
        cloudName = trimToEmpty(cloudName);
        apiKey = trimToEmpty(apiKey);
        apiSecret = trimToEmpty(apiSecret);
        uploadFolder = trimToEmpty(uploadFolder);
        if (uploadFolder.isEmpty()) {
            uploadFolder = DEFAULT_FOLDER;
        }
    }

    public boolean isConfigured() {
        return !cloudName.isEmpty() && !apiKey.isEmpty() && !apiSecret.isEmpty();
    }

    private static String trimToEmpty(String value) {
        return value == null ? "" : value.trim();
    }
}
