package com.hung.warehouse_management_system.security.jwt;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
@NullMarked
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    public static final String AUTH_ERROR_ATTR = "jwt_auth_error";

    // Tầng đầu tiên request chạm mặt — xác thực JWT thuần stateless, không truy vấn DB
    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull FilterChain filterChain) throws ServletException, IOException {
        final String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        final String jwt = authHeader.substring(7);
        if (jwt.isBlank()) {
            request.setAttribute(AUTH_ERROR_ATTR, "Invalid JWT token");
            SecurityContextHolder.clearContext();
            filterChain.doFilter(request, response);
            return;
        }

        try {
            JwtService.JwtPayload payload = jwtService.parseToken(jwt);
            String username = payload.username();
            String role = payload.role();

            if (username == null || username.isBlank() || role == null || role.isBlank()) {
                request.setAttribute(AUTH_ERROR_ATTR, "Invalid JWT token");
                SecurityContextHolder.clearContext();
            } else if (SecurityContextHolder.getContext().getAuthentication() == null) {
                String authority = role.startsWith("ROLE_") ? role : "ROLE_" + role;
                JwtUserPrincipal principal = new JwtUserPrincipal(payload.userId(), username, role);
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        principal,
                        null,
                        List.of(new SimpleGrantedAuthority(authority))
                );
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        } catch (ExpiredJwtException ex) {
            request.setAttribute(AUTH_ERROR_ATTR, "Token has expired");
            SecurityContextHolder.clearContext();
        } catch (JwtException | IllegalArgumentException ex) {
            request.setAttribute(AUTH_ERROR_ATTR, "Invalid JWT token");
            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }
}