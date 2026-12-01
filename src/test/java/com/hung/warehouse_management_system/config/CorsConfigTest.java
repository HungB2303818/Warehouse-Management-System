package com.hung.warehouse_management_system.config;

import com.hung.warehouse_management_system.config.properties.CorsProperties;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CorsConfigTest {

    @Test
    void testCorsPreflightWithWildcardAndCredentials() throws Exception {
        // Test when CORS_ALLOWED_ORIGINS is "*"
        CorsProperties corsProperties = new CorsProperties(List.of("*"));
        SecurityConfig securityConfig = new SecurityConfig(null, null, corsProperties);
        CorsConfigurationSource source = securityConfig.corsConfigurationSource();

        CorsFilter corsFilter = new CorsFilter(source);

        MockHttpServletRequest request = new MockHttpServletRequest("OPTIONS", "/api/auth/authenticate");
        request.addHeader("Origin", "http://localhost:5173");
        request.addHeader("Access-Control-Request-Method", "POST");
        request.addHeader("Access-Control-Request-Headers", "Content-Type");

        MockHttpServletResponse response = new MockHttpServletResponse();

        assertDoesNotThrow(() -> corsFilter.doFilter(request, response, (req, res) -> {}));

        assertEquals("http://localhost:5173", response.getHeader("Access-Control-Allow-Origin"));
        assertEquals("true", response.getHeader("Access-Control-Allow-Credentials"));
        assertNotNull(response.getHeader("Access-Control-Allow-Methods"));
    }

    @Test
    void testCorsPreflightWithSpecificOrigin() throws Exception {
        CorsProperties corsProperties = new CorsProperties(List.of("http://localhost:5173", "http://localhost:3000"));
        SecurityConfig securityConfig = new SecurityConfig(null, null, corsProperties);
        CorsConfigurationSource source = securityConfig.corsConfigurationSource();

        CorsFilter corsFilter = new CorsFilter(source);

        MockHttpServletRequest request = new MockHttpServletRequest("OPTIONS", "/api/auth/authenticate");
        request.addHeader("Origin", "http://localhost:5173");
        request.addHeader("Access-Control-Request-Method", "POST");
        request.addHeader("Access-Control-Request-Headers", "Content-Type");

        MockHttpServletResponse response = new MockHttpServletResponse();

        assertDoesNotThrow(() -> corsFilter.doFilter(request, response, (req, res) -> {}));

        assertEquals("http://localhost:5173", response.getHeader("Access-Control-Allow-Origin"));
        assertEquals("true", response.getHeader("Access-Control-Allow-Credentials"));
    }

    @Test
    void testCorsPropertiesSanitization() {
        CorsProperties corsProperties = new CorsProperties(List.of("  http://localhost:5173/  ", " http://localhost:3000 ", ""));
        assertEquals(List.of("http://localhost:5173", "http://localhost:3000"), corsProperties.allowedOrigins());
    }
}
