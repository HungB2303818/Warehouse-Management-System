package com.hung.warehouse_management_system.security.jwt;

import com.hung.warehouse_management_system.config.SecurityConfig;
import com.hung.warehouse_management_system.config.properties.CorsProperties;
import com.hung.warehouse_management_system.config.properties.JwtProperties;
import com.hung.warehouse_management_system.controller.AuthController;
import com.hung.warehouse_management_system.controller.MediaController;
import com.hung.warehouse_management_system.dto.auth.AuthResponse;
import com.hung.warehouse_management_system.dto.media.CloudinarySignatureResponse;
import com.hung.warehouse_management_system.entity.User;
import com.hung.warehouse_management_system.enums.Role;
import com.hung.warehouse_management_system.enums.UserStatus;
import com.hung.warehouse_management_system.security.user.UserCustom;
import com.hung.warehouse_management_system.service.AuthService;
import com.hung.warehouse_management_system.service.MediaService;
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
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Date;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = {MediaController.class, AuthController.class})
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
    private AuthenticationProvider authenticationProvider;

    @MockitoBean
    private UserDetailsService userDetailsService;

    private UserCustom sampleUser() {
        User user = User.builder()
                .userId(1L)
                .username("admin")
                .email("admin@example.com")
                .passwordHash("hashed")
                .role(Role.ADMIN)
                .status(UserStatus.ACTIVE)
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
        UserCustom user = sampleUser();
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
    void protectedEndpoint_returns401_whenTokenExpired() throws Exception {
        byte[] keyBytes = Decoders.BASE64.decode(jwtProperties.secret());
        String expiredToken = Jwts.builder()
                .setSubject("admin")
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
    void protectedEndpoint_returns401_whenUserNotFound() throws Exception {
        UserCustom user = sampleUser();
        String token = jwtService.generateToken(user, 1L, "ADMIN");
        when(userDetailsService.loadUserByUsername("admin"))
                .thenThrow(new UsernameNotFoundException("User not found!"));

        mockMvc.perform(post("/api/media/upload-signature")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.error").value("Unauthorized"))
                .andExpect(jsonPath("$.message").value("User not found"));
    }

    @Test
    void authEndpoint_allowsRequest_evenWhenStaleExpiredTokenSent() throws Exception {
        byte[] keyBytes = Decoders.BASE64.decode(jwtProperties.secret());
        String expiredToken = Jwts.builder()
                .setSubject("admin")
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
    void protectedEndpoint_returns200_whenTokenValid() throws Exception {
        UserCustom user = sampleUser();
        String token = jwtService.generateToken(user, 1L, "ADMIN");
        when(userDetailsService.loadUserByUsername("admin")).thenReturn(user);
        when(mediaService.createUploadSignature()).thenReturn(
                new CloudinarySignatureResponse("sig", 1700000000L, "key", "cloud", "folder")
        );

        mockMvc.perform(post("/api/media/upload-signature")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.signature").value("sig"));
    }
}
