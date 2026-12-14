package com.hung.warehouse_management_system.security.jwt;

import java.security.Principal;

public record JwtUserPrincipal(
        Long userId,
        String username,
        String role
) implements Principal {

    @Override
    public String getName() {
        return username;
    }
}
