package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.config.properties.CloudinaryProperties;
import com.hung.warehouse_management_system.dto.media.CloudinarySignatureResponse;
import com.hung.warehouse_management_system.exception.custom.MediaNotConfiguredException;
import com.hung.warehouse_management_system.service.MediaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.HexFormat;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

@Service
@Slf4j
public class CloudinaryMediaServiceImpl implements MediaService {

    private static final String CLOUDINARY_HOST = "res.cloudinary.com";
    private static final String DESTROY_URL_TEMPLATE = "https://api.cloudinary.com/v1_1/%s/image/destroy";

    private final CloudinaryProperties properties;
    private final RestClient restClient;

    @Autowired
    public CloudinaryMediaServiceImpl(CloudinaryProperties properties) {
        this(properties, RestClient.create());
    }

    CloudinaryMediaServiceImpl(CloudinaryProperties properties, RestClient restClient) {
        this.properties = properties;
        this.restClient = restClient;
    }

    @Override
    public CloudinarySignatureResponse createUploadSignature() {
        if (!properties.isConfigured()) {
            throw new MediaNotConfiguredException(
                    "Cloudinary is not configured. Set CLOUDINARY_CLOUD_NAME, CLOUDINARY_API_KEY, and CLOUDINARY_API_SECRET.");
        }

        long timestamp = Instant.now().getEpochSecond();
        Map<String, String> paramsToSign = new TreeMap<>();
        paramsToSign.put("folder", properties.uploadFolder());
        paramsToSign.put("timestamp", String.valueOf(timestamp));

        String signature = sign(paramsToSign, properties.apiSecret());
        return new CloudinarySignatureResponse(
                signature,
                timestamp,
                properties.apiKey(),
                properties.cloudName(),
                properties.uploadFolder()
        );
    }

    @Override
    public void validateImageUrl(String imageUrl) {
        if (imageUrl == null || imageUrl.isBlank()) {
            return;
        }
        String trimmed = imageUrl.trim();
        URI uri;
        try {
            uri = URI.create(trimmed);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Invalid imageUrl format", ex);
        }

        if (!"https".equalsIgnoreCase(uri.getScheme())
                || !CLOUDINARY_HOST.equalsIgnoreCase(uri.getHost())) {
            throw new IllegalArgumentException("imageUrl must be an HTTPS Cloudinary URL");
        }

        if (properties.isConfigured()) {
            String expectedPrefix = "/" + properties.cloudName() + "/";
            String path = uri.getPath();
            if (path == null || !path.startsWith(expectedPrefix)) {
                throw new IllegalArgumentException("imageUrl does not belong to configured Cloudinary cloud");
            }
        }
    }

    @Override
    public void deleteImage(String publicId) {
        if (publicId == null || publicId.isBlank() || !properties.isConfigured()) {
            return;
        }

        long timestamp = Instant.now().getEpochSecond();
        Map<String, String> paramsToSign = new TreeMap<>();
        paramsToSign.put("public_id", publicId.trim());
        paramsToSign.put("timestamp", String.valueOf(timestamp));
        String signature = sign(paramsToSign, properties.apiSecret());

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("public_id", publicId.trim());
        form.add("timestamp", String.valueOf(timestamp));
        form.add("api_key", properties.apiKey());
        form.add("signature", signature);

        String endpoint = String.format(DESTROY_URL_TEMPLATE, properties.cloudName());
        try {
            restClient.post()
                    .uri(endpoint)
                    .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .body(form)
                    .retrieve()
                    .toBodilessEntity();
        } catch (RestClientException ex) {
            log.warn("Failed to delete Cloudinary image with publicId={}: {}", publicId, ex.getMessage());
        }
    }

    static String sign(Map<String, String> sortedParams, String apiSecret) {
        String payload = sortedParams.entrySet().stream()
                .map(entry -> entry.getKey() + "=" + entry.getValue())
                .collect(Collectors.joining("&"))
                + apiSecret;
        try {
            MessageDigest sha1 = MessageDigest.getInstance("SHA-1");
            byte[] digest = sha1.digest(payload.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("SHA-1 algorithm unavailable", ex);
        }
    }
}
