package com.hung.warehouse_management_system.security.jwt;

import com.hung.warehouse_management_system.config.SecurityConfig;
import com.hung.warehouse_management_system.config.properties.CorsProperties;
import com.hung.warehouse_management_system.config.properties.JwtProperties;
import com.hung.warehouse_management_system.controller.AuthController;
import com.hung.warehouse_management_system.controller.MediaController;
import com.hung.warehouse_management_system.controller.UserController;
import com.hung.warehouse_management_system.dto.auth.AuthResponse;
import com.hung.warehouse_management_system.dto.media.CloudinarySignatureResponse;
import com.hung.warehouse_management_system.dto.user.UserResponse;
import com.hung.warehouse_management_system.entity.User;
import com.hung.warehouse_management_system.enums.Role;
import com.hung.warehouse_management_system.enums.UserStatus;
import com.hung.warehouse_management_system.security.user.UserCustom;
import com.hung.warehouse_management_system.service.AuthService;
import com.hung.warehouse_management_system.service.MediaService;
import com.hung.warehouse_management_system.service.UserService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import jakarta.servlet.FilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = {MediaController.class, AuthController.class, UserController.class})
@EnableConfigurationProperties({JwtProperties.class, CorsProperties.class})
@Import({
        SecurityConfig.class,
        JwtAuthenticationFilter.class,
        JwtAuthenticationEntryPoint.class,
        JwtService.class
})
class JwtAuthenticationSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private JwtProperties jwtProperties;

    @MockitoBean
    private MediaService mediaService;

    @MockitoBean
    private AuthService authService;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private AuthenticationProvider authenticationProvider;

    @MockitoBean
    private UserDetailsService userDetailsService;

    private UserCustom sampleUser(Role role, UserStatus status) {
        User user = User.builder()
                .userId(1L)
                .username("admin")
                .email("admin@example.com")
                .passwordHash("hashed")
                .role(role)
                .status(status)
                .build();
        return new UserCustom(user);
    }

    @Test
    void protectedEndpoint_returns401_whenMissingToken() throws Exception {
        mockMvc.perform(post("/api/media/upload-signature"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.error").value("Unauthorized"))
                .andExpect(jsonPath("$.message").value("Authentication is required"));
    }

    @Test
    void protectedEndpoint_returns401_whenTokenSignatureTampered() throws Exception {
        UserCustom user = sampleUser(Role.ADMIN, UserStatus.ACTIVE);
        String token = jwtService.generateToken(user, 1L, "ADMIN");
        String tamperedToken = token.substring(0, token.length() - 4) + "AAAA";

        mockMvc.perform(post("/api/media/upload-signature")
                        .header("Authorization", "Bearer " + tamperedToken))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.error").value("Unauthorized"))
                .andExpect(jsonPath("$.message").value("Invalid JWT token"));
    }

    @Test
    void protectedEndpoint_returns401_whenPayloadRoleTampered() throws Exception {
        UserCustom user = sampleUser(Role.STAFF, UserStatus.ACTIVE);
        String token = jwtService.generateToken(user, 1L, "STAFF");
        String[] parts = token.split("\\.");
        String originalPayload = new String(Base64.getUrlDecoder().decode(parts[1]), StandardCharsets.UTF_8);
        String forgedPayloadJson = originalPayload.replace("\"STAFF\"", "\"ADMIN\"");
        String forgedPayload = Base64.getUrlEncoder().withoutPadding()
                .encodeToString(forgedPayloadJson.getBytes(StandardCharsets.UTF_8));
        String forgedToken = parts[0] + "." + forgedPayload + "." + parts[2];

        mockMvc.perform(post("/api/media/upload-signature")
                        .header("Authorization", "Bearer " + forgedToken))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.error").value("Unauthorized"))
                .andExpect(jsonPath("$.message").value("Invalid JWT token"));
    }

    @Test
    void protectedEndpoint_returns401_whenTokenExpired() throws Exception {
        byte[] keyBytes = Decoders.BASE64.decode(jwtProperties.secret());
        String expiredToken = Jwts.builder()
                .setSubject("admin")
                .claim("role", "ADMIN")
                .setIssuer(jwtProperties.issuer())
                .setIssuedAt(new Date(System.currentTimeMillis() - 120_000))
                .setExpiration(new Date(System.currentTimeMillis() - 60_000))
                .signWith(Keys.hmacShaKeyFor(keyBytes), SignatureAlgorithm.HS256)
                .compact();

        mockMvc.perform(post("/api/media/upload-signature")
                        .header("Authorization", "Bearer " + expiredToken))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.error").value("Unauthorized"))
                .andExpect(jsonPath("$.message").value("Token has expired"));
    }

    @Test
    void protectedEndpoint_returns401_whenRoleClaimMissing() throws Exception {
        byte[] keyBytes = Decoders.BASE64.decode(jwtProperties.secret());
        String tokenWithoutRole = Jwts.builder()
                .setSubject("admin")
                .setIssuer(jwtProperties.issuer())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 60_000))
                .signWith(Keys.hmacShaKeyFor(keyBytes), SignatureAlgorithm.HS256)
                .compact();

        mockMvc.perform(post("/api/media/upload-signature")
                        .header("Authorization", "Bearer " + tokenWithoutRole))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.error").value("Unauthorized"))
                .andExpect(jsonPath("$.message").value("Invalid JWT token"));
    }

    @Test
    void authEndpoint_allowsRequest_evenWhenStaleExpiredTokenSent() throws Exception {
        byte[] keyBytes = Decoders.BASE64.decode(jwtProperties.secret());
        String expiredToken = Jwts.builder()
                .setSubject("admin")
                .claim("role", "ADMIN")
                .setIssuer(jwtProperties.issuer())
                .setIssuedAt(new Date(System.currentTimeMillis() - 120_000))
                .setExpiration(new Date(System.currentTimeMillis() - 60_000))
                .signWith(Keys.hmacShaKeyFor(keyBytes), SignatureAlgorithm.HS256)
                .compact();

        when(authService.authenticate(any())).thenReturn(new AuthResponse("new-token", null));

        mockMvc.perform(post("/api/auth/authenticate")
                        .header("Authorization", "Bearer " + expiredToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"admin\",\"password\":\"123456\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("new-token"));
    }

    @Test
    void protectedEndpoint_authenticatesStatelessly_withoutCallingUserDetailsService() throws Exception {
        UserCustom user = sampleUser(Role.ADMIN, UserStatus.ACTIVE);
        String token = jwtService.generateToken(user, 1L, "ADMIN");
        when(mediaService.createUploadSignature()).thenReturn(
                new CloudinarySignatureResponse("sig", 1700000000L, "key", "cloud", "folder")
        );
        UserResponse userResponse = new UserResponse();
        userResponse.setUserId(1L);
        userResponse.setUsername("admin");
        userResponse.setEmail("admin@example.com");
        userResponse.setRole(Role.ADMIN);
        userResponse.setStatus(UserStatus.ACTIVE);
        when(userService.getByUsername("admin")).thenReturn(userResponse);

        mockMvc.perform(post("/api/media/upload-signature")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.signature").value("sig"));

        mockMvc.perform(get("/api/users/me")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("admin"))
                .andExpect(jsonPath("$.role").value("ADMIN"));

        verifyNoInteractions(userDetailsService);
    }

    @Test
    void jwtFilter_populatesStatelessPrincipalAndRoleAuthority() throws Exception {
        UserCustom user = sampleUser(Role.ADMIN, UserStatus.ACTIVE);
        String token = jwtService.generateToken(user, 42L, "ADMIN");

        JwtAuthenticationFilter filter = new JwtAuthenticationFilter(jwtService);
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/users/me");
        request.addHeader("Authorization", "Bearer " + token);
        MockHttpServletResponse response = new MockHttpServletResponse();

        SecurityContextHolder.clearContext();
        try {
            FilterChain chain = (req, res) -> {
                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                assertNotNull(auth);
                assertEquals("admin", auth.getName());
                JwtUserPrincipal principal = assertInstanceOf(JwtUserPrincipal.class, auth.getPrincipal());
                assertEquals(42L, principal.userId());
                assertEquals("admin", principal.username());
                assertEquals("ADMIN", principal.role());
                assertTrue(auth.getAuthorities().stream()
                        .anyMatch(a -> "ROLE_ADMIN".equals(a.getAuthority())));
            };
            filter.doFilter(request, response, chain);
        } finally {
            SecurityContextHolder.clearContext();
        }
    }

    @Test
    void userCustom_checksAccountStatus() {
        UserCustom active = sampleUser(Role.ADMIN, UserStatus.ACTIVE);
        UserCustom inactive = sampleUser(Role.STAFF, UserStatus.INACTIVE);
        UserCustom locked = sampleUser(Role.STAFF, UserStatus.LOCKED);

        assertTrue(active.isEnabled());
        assertTrue(active.isAccountNonLocked());
        assertFalse(inactive.isEnabled());
        assertTrue(inactive.isAccountNonLocked());
        assertFalse(locked.isEnabled());
        assertFalse(locked.isAccountNonLocked());
    }
}
