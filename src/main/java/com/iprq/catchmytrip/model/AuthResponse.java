package com.iprq.catchmytrip.model;

public record AuthResponse(
        String token,
        AuthUser user
) {
}
