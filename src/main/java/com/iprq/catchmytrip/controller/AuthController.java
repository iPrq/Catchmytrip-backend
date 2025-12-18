package com.iprq.catchmytrip.controller;

import com.iprq.catchmytrip.model.AuthCredentials;
import com.iprq.catchmytrip.model.AuthResponse;
import com.iprq.catchmytrip.model.AuthUser;
import com.iprq.catchmytrip.services.AuthService;
import jakarta.validation.Valid;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody AuthCredentials credentials) {
        return authService.register(credentials);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthCredentials credentials) {
        return authService.login(credentials);
    }

    @GetMapping("/verify")
    public ResponseEntity<AuthUser> verify(
            @RequestParam(value = "token", required = false) String token,
            @RequestHeader(value = "Authorization", required = false) String authorization
    ) {
        String resolvedToken = resolveToken(token, authorization);
        if (resolvedToken == null) {
            return ResponseEntity.status(401).build();
        }
        Optional<AuthUser> user = authService.verify(resolvedToken);
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(401).build());
    }

    private String resolveToken(String token, String authorization) {
        if (token != null && !token.isBlank()) {
            return token;
        }
        if (authorization != null && authorization.toLowerCase().startsWith("bearer ")) {
            return authorization.substring("bearer ".length());
        }
        return null;
    }
}
