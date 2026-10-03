package com.hung.warehouse_management_system.config.properties;

import io.jsonwebtoken.io.DecodingException;
import io.jsonwebtoken.io.Decoders;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.jwt")
public record JwtProperties(
        String secret,
        String issuer,
        long expirationMs
) {
    /**
     * HS256 needs at least 256 bits of key material. A shorter key is rejected by
     * {@code Keys.hmacShaKeyFor} on first use, which would otherwise mean the very
     * first login after a deploy is where a bad JWT_SECRET finally surfaces.
     */
    private static final int MIN_SECRET_BYTES = 32;

    public JwtProperties {
        if (secret == null || secret.isBlank()) {
            throw new IllegalStateException("Missing required property app.jwt.secret (set env JWT_SECRET)");
        }
        if (expirationMs <= 0) {
            throw new IllegalStateException("app.jwt.expiration-ms must be greater than 0");
        }
        validateBase64(secret);
    }

    /**
     * Decodes with the same decoder {@code JwtService} uses, so a secret accepted here
     * is guaranteed to be usable there.
     */
    private static void validateBase64(String secret) {
        byte[] keyBytes;
        try {
            keyBytes = Decoders.BASE64.decode(secret);
        } catch (DecodingException | IllegalArgumentException ex) {
            throw new IllegalStateException(
                    "Property app.jwt.secret is not valid base64 (env JWT_SECRET). "
                            + "Generate one with: openssl rand -base64 48", ex);
        }
        if (keyBytes.length < MIN_SECRET_BYTES) {
            throw new IllegalStateException(
                    "Property app.jwt.secret must decode to at least " + MIN_SECRET_BYTES
                            + " bytes for HS256 but decoded to " + keyBytes.length
                            + ". Generate one with: openssl rand -base64 48");
        }
    }
}
