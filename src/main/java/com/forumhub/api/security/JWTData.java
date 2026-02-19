package com.forumhub.api.security;

public record JWTData(
        String issuer,
        String subject,
        Long id,
        String role
) {
}
