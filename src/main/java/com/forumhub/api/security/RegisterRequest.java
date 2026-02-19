package com.forumhub.api.security;

public record RegisterRequest(
        String username,
        String password,
        Role role) {
}
